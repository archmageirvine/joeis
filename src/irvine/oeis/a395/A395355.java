package irvine.oeis.a395;

import irvine.oeis.SpiralKnightGame;

/**
 * A395355 Follow the spiral in A392177 and A392178 as it is populated with black and red knights. If black places a black knight in square s, append s to the sequence; if red places a red knight in square s, append -s to the sequence.
 * @author Gregory Morse
 */
public class A395355 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A395355() {
    super(0, 2, Rule.STANDARD, Output.SIGNED_MOVE, 0);
  }
}
