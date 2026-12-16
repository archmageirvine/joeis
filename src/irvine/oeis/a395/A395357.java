package irvine.oeis.a395;

import irvine.oeis.SpiralKnightGame;

/**
 * A395357 The completed spiral of black and red knights (as in A392177, A392178, A395355) read in order, with +n indicating a black knight, -n indicating a red knight, and 0 (except for the initial 0, which is special) indicating an unoccupied square.
 * @author Gregory Morse
 */
public class A395357 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A395357() {
    super(0, 2, Rule.STANDARD, Output.SIGNED_CELL, 0);
  }
}
