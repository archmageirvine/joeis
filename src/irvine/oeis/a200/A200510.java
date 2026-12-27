package irvine.oeis.a200;

import irvine.oeis.PowerSquareObstruction;

/**
 * A200510 Least m&gt;0 such that n = 10^x-y^2 (mod m) has no solution, or 0 if no such m exists.
 * @author Gregory Morse
 */
public class A200510 extends PowerSquareObstruction {

  /** Construct the sequence. */
  public A200510() {
    super(10, false);
  }
}
