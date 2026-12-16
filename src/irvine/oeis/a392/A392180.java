package irvine.oeis.a392;

import irvine.oeis.SpiralKnightGame;

/**
 * A392180 At square n in the black/red knights spiral discussed in A392177-A392179, suppose we have seen a total of Nb black knights and Nr red knights so far; then a(n) = Nb-Nr.
 * @author Gregory Morse
 */
public class A392180 extends SpiralKnightGame {

  /** Construct the sequence. */
  public A392180() {
    super(0, 2, Rule.STANDARD, Output.BALANCE, 0);
  }
}
