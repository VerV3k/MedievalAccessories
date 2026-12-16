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
    private static void box(PartDefinition p,String n,float x,float y,float z,float w,float h,float d,float rx,float ry,float rz) {
        int part = uvPart++;
        int u = (part % 4) * 64;
        int v = (part / 4) * 64;
        p.addOrReplaceChild(n,CubeListBuilder.create().texOffs(u,v).addBox(x,y,z,w,h,d),PartPose.offsetAndRotation(0,0,0,rx,ry,rz));
    }
    private static void elfEars(PartDefinition r) {
        box(r,"lb",-7,-6,-1,4,2,2,0,0,-0.18F); box(r,"lt",-10,-7,-.5F,4,1,1,0,0,-.38F);
        box(r,"rb",3,-6,-1,4,2,2,0,0,.18F); box(r,"rt",6,-7,-.5F,4,1,1,0,0,.38F);
    }
    private static void demonHorns(PartDefinition r) {
        box(r,"l1",-4,-9,-1,2,3,2,-.25F,0,-.35F); box(r,"l2",-6,-12,-1,2,3,2,-.45F,0,-.55F); box(r,"l3",-7,-14,-.5F,1,3,1,-.5F,0,-.6F);
        box(r,"r1",2,-9,-1,2,3,2,-.25F,0,.35F); box(r,"r2",4,-12,-1,2,3,2,-.45F,0,.55F); box(r,"r3",6,-14,-.5F,1,3,1,-.5F,0,.6F);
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
        box(r,"stem",-4,-8,-4,8,1,1,0,0,0); box(r,"la",-5,-9,-3,2,1,2,0,0,-.5F);
        box(r,"lb",-4,-10,-2,2,1,2,0,0,-.5F); box(r,"ra",3,-9,-3,2,1,2,0,0,.5F); box(r,"rb",2,-10,-2,2,1,2,0,0,.5F);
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
        box(r,"lb",-4,-9,-1,2,3,2,-.25F,0,-.2F); box(r,"lm",-6,-12,-1,2,4,2,-.35F,0,-.4F);
        box(r,"lt",-8,-13,-1,2,3,2,-.2F,0,-.5F); box(r,"li",-3,-13,-1,2,3,2,.2F,0,-.2F);
        box(r,"rb",2,-9,-1,2,3,2,-.25F,0,.2F); box(r,"rm",4,-12,-1,2,4,2,-.35F,0,.4F);
        box(r,"rt",6,-13,-1,2,3,2,-.2F,0,.5F); box(r,"ri",1,-13,-1,2,3,2,.2F,0,.2F);
    }
}
