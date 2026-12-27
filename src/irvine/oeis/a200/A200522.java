package irvine.oeis.a200;

import irvine.oeis.PowerSquareObstruction;

/**
 * A200522 Least m&gt;0 such that n = 2^x-y^2 (mod m) has no solution, or 0 if no such m exists.
 * @author Gregory Morse
 */
public class A200522 extends PowerSquareObstruction {

  /** Construct the sequence. */
  public A200522() {
    super(2, false);
  }
}
