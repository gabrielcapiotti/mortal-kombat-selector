package com.mortalkombat.config;

import com.mortalkombat.model.Fighter;
import com.mortalkombat.repository.FighterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

        @Autowired
        private FighterRepository fighterRepository;

        @Override
        public void run(String... args) throws Exception {
                createFighter("Scorpion", "Get Over Here!",
                                "https://static.wikia.nocookie.net/mkwikia/images/6/6f/Scorpion_MK11.png",
                                95, 90, 75, 85, "Spear (Get Over Here!)", "Netherrealm", "Classic",
                                "Hanzo Hasashi, once a member of the Shirai Ryu ninja clan, was killed by Sub-Zero and resurrected as the vengeful specter Scorpion.");

                createFighter("Scorpion", "Hellfire Warrior",
                                "https://static.wikia.nocookie.net/mkwikia/images/6/6f/Scorpion_MK11.png",
                                100, 95, 70, 90, "Hellfire Spear", "Netherrealm", "Hellfire",
                                "Embracing the flames of the Netherrealm, this variant of Scorpion channels pure hellfire in combat.");

                createFighter("Sub-Zero", "The Grandmaster",
                                "https://static.wikia.nocookie.net/mkwikia/images/0/07/Sub-Zero_MK11.png",
                                90, 85, 90, 80, "Ice Ball", "Earthrealm", "Classic",
                                "Kuai Liang, the younger brother of the original Sub-Zero, assumed the mantle after his brother's death and became Grandmaster of the Lin Kuei.");

                createFighter("Sub-Zero", "Master of Ice",
                                "https://static.wikia.nocookie.net/mkwikia/images/0/07/Sub-Zero_MK11.png",
                                85, 90, 95, 75, "Ice Klone", "Earthrealm", "Cryomancer",
                                "Mastering the ancient cryomancer arts, Sub-Zero can create ice constructs and freeze opponents solid.");

                createFighter("Liu Kang", "The Chosen One",
                                "https://static.wikia.nocookie.net/mkwikia/images/3/3d/Liu_Kang_MK11.png",
                                100, 95, 70, 90, "Flying Dragon Kick", "Earthrealm", "Classic",
                                "A Shaolin monk and champion of Mortal Kombat, Liu Kang has defeated Shang Tsung and Shao Kahn to save Earthrealm.");

                createFighter("Liu Kang", "God of Fire",
                                "https://static.wikia.nocookie.net/mkwikia/images/3/3d/Liu_Kang_MK11.png",
                                100, 100, 80, 95, "Divine Dragon Fire", "Earthrealm", "Fire God",
                                "Ascended to godhood, Liu Kang now wields the power of fire and time itself to protect all realms.");

                createFighter("Raiden", "God of Thunder",
                                "https://static.wikia.nocookie.net/mkwikia/images/1/14/Raiden_MK11.png",
                                85, 100, 80, 75, "Lightning Bolt", "Earthrealm", "Classic",
                                "The eternal God of Thunder and protector of Earthrealm, Raiden has guided Earth's warriors through countless battles.");

                createFighter("Raiden", "Dark Thunder God",
                                "https://static.wikia.nocookie.net/mkwikia/images/1/14/Raiden_MK11.png",
                                90, 100, 85, 80, "Dark Lightning", "Earthrealm", "Dark",
                                "Corrupted by rage and determination, Dark Raiden will stop at nothing to protect Earthrealm, even if it means becoming ruthless.");

                createFighter("Kitana", "Princess of Edenia",
                                "https://static.wikia.nocookie.net/mkwikia/images/e/e0/Kitana_MK11.png",
                                85, 80, 75, 95, "Fan Throw", "Edenia", "Classic",
                                "The princess of Edenia, Kitana was raised as Shao Kahn's daughter but discovered her true heritage and joined the forces of good.");

                createFighter("Kitana", "Mournful Warrior",
                                "https://static.wikia.nocookie.net/mkwikia/images/e/e0/Kitana_MK11.png",
                                80, 85, 80, 100, "Jade's Staff", "Edenia", "Mournful",
                                "Wielding the weapons of her fallen friend Jade, Kitana honors her memory while fighting for Edenia's freedom.");

                createFighter("Sonya Blade", "Special Forces Commander",
                                "https://static.wikia.nocookie.net/mkwikia/images/5/5c/Sonya_Blade_MK11.png",
                                90, 85, 80, 85, "Energy Rings", "Earthrealm", "Classic",
                                "A member of the U.S. Special Forces, Sonya has dedicated her life to defending Earthrealm from otherworldly threats.");

                createFighter("Sonya Blade", "Covert Operative",
                                "https://static.wikia.nocookie.net/mkwikia/images/5/5c/Sonya_Blade_MK11.png",
                                85, 90, 75, 95, "Drone Strike", "Earthrealm", "Covert Ops",
                                "Utilizing advanced military technology and stealth tactics, Sonya executes precision strikes against her enemies.");

                createFighter("Johnny Cage", "Hollywood Action Star",
                                "https://static.wikia.nocookie.net/mkwikia/images/9/96/Johnny_Cage_MK11.png",
                                85, 80, 70, 90, "Shadow Kick", "Earthrealm", "Classic",
                                "A Hollywood action star who discovered his ancient warrior lineage, Johnny Cage fights to protect Earthrealm with style.");

                createFighter("Johnny Cage", "The Stunt Double",
                                "https://static.wikia.nocookie.net/mkwikia/images/9/96/Johnny_Cage_MK11.png",
                                80, 85, 75, 95, "Mimic Shadow Kick", "Earthrealm", "Stunt Double",
                                "Creating shadow clones of himself, Johnny can overwhelm opponents with coordinated attacks from multiple angles.");

                createFighter("Kung Lao", "Descendant of the Great Kung Lao",
                                "https://static.wikia.nocookie.net/mkwikia/images/a/a8/Kung_Lao_MK11.png",
                                90, 90, 75, 88, "Hat Throw", "Earthrealm", "Classic",
                                "A Shaolin monk and descendant of the Great Kung Lao, he seeks to honor his ancestor's legacy and prove himself as a warrior.");

                createFighter("Kung Lao", "The Tempest",
                                "https://static.wikia.nocookie.net/mkwikia/images/a/a8/Kung_Lao_MK11.png",
                                85, 95, 70, 95, "Orbiting Hat", "Earthrealm", "Tempest",
                                "Mastering the art of the spinning hat, Kung Lao creates devastating whirlwinds that trap and slice his opponents.");

                System.out.println("✅ Data initialized with 16 Mortal Kombat fighters!");
        }

        private void createFighter(String name, String title, String imageUrl,
                        int health, int attack, int defense, int speed,
                        String specialMove, String faction, String variant,
                        String description) {
                Fighter fighter = new Fighter();
                fighter.setName(name);
                fighter.setTitle(title);
                fighter.setImageUrl(imageUrl);
                fighter.setHealth(health);
                fighter.setAttack(attack);
                fighter.setDefense(defense);
                fighter.setSpeed(speed);
                fighter.setSpecialMove(specialMove);
                fighter.setFaction(faction);
                fighter.setVariant(variant);
                fighter.setDescription(description);
                fighterRepository.save(fighter);
        }
}
