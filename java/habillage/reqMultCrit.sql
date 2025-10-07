select a1.c_action,acr_act,lib_action,datdeb_act,datfin_act,dc,dnc,idnc,ction,otp_ori from Action a1
left join Action_Objectif a2 on a1.c_action=a2.c_action left join Objectif a3 on a2.c_objectif
=a3.c_objectif left join Action_Pt_Vigil a4 on a1.c_action=a4.c_action left join Pt_vigil a5 
on a4.c_pt_vigil = a5.c_pt_vigil left join Action_Indic a6 on a1.c_action=a6.c_action 
left join Indic a7 on a7.c_indic=a6.c_indic where 1=1
