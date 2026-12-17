package ru.medievalaccessories.client;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.model.geom.PartPose;

public final class AccessoryModels {
    private static int uvPart;
    private AccessoryModels() {}
    public static ModelPart bake(String key) {
        uvPart = 0;
        MeshDefinition mesh=new MeshDefinition();
        PartDefinition r=mesh.getRoot();
        switch(key) {
            case "elf_ears" -> elfEars(r);
            case "demon_horns" -> demonHorns(r);
            case "crown" -> crown(r);
            case "royal_circlet" -> circlet(r);
            case "laurel_wreath" -> laurel(r);
            case "wizard_hat" -> wizardHat(r);
            case "headband" -> headband(r);
            case "deer_antlers" -> antlers(r);
        }
        return LayerDefinition.create(mesh,256,256).bakeRoot();
    }
    // Each cube rotates around its own center, not around the center of the player's head.
    // The supplied x/y/z values remain the cube's minimum corner in head-local coordinates.
    private static void box(PartDefinition p,String n,float x,float y,float z,float w,float h,float d,float rx,float ry,float rz) {
        int part = uvPart++;
        int u = (part % 4) * 64;
        int v = (part / 4) * 64;
        float cx = x + w / 2.0F;
        float cy = y + h / 2.0F;
        float cz = z + d / 2.0F;
        p.addOrReplaceChild(n,
            CubeListBuilder.create().texOffs(u,v).addBox(-w/2.0F,-h/2.0F,-d/2.0F,w,h,d),
            PartPose.offsetAndRotation(cx,cy,cz,rx,ry,rz));
    }
    private static void elfEarBox(PartDefinition p,String n,float x,float y,float z,
                              float w,float h,float d,float rz) {
    int part = uvPart++;
    int u = (part % 4) * 64;
    int v = (part / 4) * 64;
    p.addOrReplaceChild(n,
        CubeListBuilder.create().texOffs(u,v).addBox(x,y,z,w,h,d),
        PartPose.offsetAndRotation(0,0,0,0,0,rz));
}
private static void elfEars(PartDefinition r) {
    elfEarBox(r,"lb",-7,-6,-1,4,2,2,-0.18F);
    elfEarBox(r,"lt",-10,-7,-.5F,4,1,1,-0.38F);
    elfEarBox(r,"rb",3,-6,-1,4,2,2,.18F);
    elfEarBox(r,"rt",6,-7,-.5F,4,1,1,.38F);
}
    private static void demonHorns(PartDefinition r) {
        // Slight overlaps between segments prevent visible gaps after rotation.
        box(r,"l1",-4,-9,-1,3,4,2,-.18F,0,-.28F);
        box(r,"l2",-6,-12,-1,3,4,2,-.28F,0,-.42F);
        box(r,"l3",-7,-15,-.5F,2,4,1,-.35F,0,-.52F);
        box(r,"r1",1,-9,-1,3,4,2,-.18F,0,.28F);
        box(r,"r2",3,-12,-1,3,4,2,-.28F,0,.42F);
        box(r,"r3",5,-15,-.5F,2,4,1,-.35F,0,.52F);
    }
    private static void crown(PartDefinition r) {
        box(r,"band",-4,-9,-4,8,2,8,0,0,0); box(r,"front",-1,-12,-4,2,3,2,0,0,0);
        box(r,"left",-4,-11,-3,2,2,2,0,0,-.2F); box(r,"right",2,-11,-3,2,2,2,0,0,.2F); box(r,"back",-1,-11,2,2,2,2,0,0,0);
    }
    private static void circlet(PartDefinition r) {
        box(r,"front",-4,-8,-4,8,1,1,0,0,0); box(r,"left",-4,-8,-3,1,1,6,0,0,0);
        box(r,"right",3,-8,-3,1,1,6,0,0,0); box(r,"gem",-1,-10,-4,2,2,1,0,0,0);
    }
    private static void laurel(PartDefinition r) {
        // A connected wreath band around the forehead and temples.
        box(r,"front",-4,-8,-4,8,1,2,0,0,0);
        box(r,"left",-5,-8,-3,2,1,6,0,0,0);
        box(r,"right",3,-8,-3,2,1,6,0,0,0);
        box(r,"back",-4,-8,2,8,1,2,0,0,0);
        // Leaves overlap their stems slightly so no detached-looking gaps appear.
        box(r,"leaf_l1",-5,-9,-3,3,1,2,0,0,-.35F);
        box(r,"leaf_l2",-4,-10,-1,3,1,2,0,0,-.45F);
        box(r,"leaf_l3",-3,-9,1,3,1,2,0,0,-.25F);
        box(r,"leaf_r1",2,-9,-3,3,1,2,0,0,.35F);
        box(r,"leaf_r2",1,-10,-1,3,1,2,0,0,.45F);
        box(r,"leaf_r3",0,-9,1,3,1,2,0,0,.25F);
    }
    private static void wizardHat(PartDefinition r) {
        box(r,"brim",-6,-9,-6,12,1,12,0,0,0); box(r,"lower",-4,-12,-4,8,3,8,0,0,0);
        box(r,"mid",-3,-15,-3,6,3,6,0,0,0); box(r,"upper",-2,-18,-2,4,3,4,0,0,0); box(r,"tip",-1,-20,-1,2,2,2,0,0,0);
    }
    private static void headband(PartDefinition r) {
        box(r,"front",-4,-8,-4,8,2,1,0,0,0); box(r,"left",-4,-8,-3,1,2,6,0,0,0);
        box(r,"right",3,-8,-3,1,2,6,0,0,0); box(r,"knot",-1,-7,-5,2,2,1,0,0,0);
    }
    private static void antlers(PartDefinition r) {
        // Main stems and tines overlap at every junction.
        box(r,"lb",-4,-10,-1,3,4,2,-.18F,0,-.20F);
        box(r,"lm",-6,-13,-1,3,4,2,-.28F,0,-.38F);
        box(r,"lt",-8,-15,-1,3,4,2,-.18F,0,-.48F);
        box(r,"li",-3,-14,-1,3,4,2,.18F,0,-.18F);
        box(r,"rb",1,-10,-1,3,4,2,-.18F,0,.20F);
        box(r,"rm",3,-13,-1,3,4,2,-.28F,0,.38F);
        box(r,"rt",5,-15,-1,3,4,2,-.18F,0,.48F);
        box(r,"ri",0,-14,-1,3,4,2,.18F,0,.18F);
    }
}
