package irvine.oeis.a200;

import irvine.oeis.PowerSquareObstruction;

/**
 * A200523 Least m&gt;0 such that n = 3^x-y^2 (mod m) has no solution, or 0 if no such m exists.
 * @author Gregory Morse
 */
public class A200523 extends PowerSquareObstruction {

  /** Construct the sequence. */
  public A200523() {
    super(3, false);
  }
}
