package irvine.oeis.a200;

import irvine.oeis.PowerSquareObstruction;

/**
 * A200524 Least m&gt;0 such that n = 4^x-y^2 (mod m) has no solution, or 0 if no such m exists.
 * @author Gregory Morse
 */
public class A200524 extends PowerSquareObstruction {

  /** Construct the sequence. */
  public A200524() {
    super(4, false);
  }
}
