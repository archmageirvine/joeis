package irvine.oeis.a200;

import irvine.oeis.PowerSquareObstruction;

/**
 * A200516 Least m&gt;0 such that n = y^2 - 6^x (mod m) has no solution, or 0 if no such m exists.
 * @author Gregory Morse
 */
public class A200516 extends PowerSquareObstruction {

  /** Construct the sequence. */
  public A200516() {
    super(6, true);
  }
}
