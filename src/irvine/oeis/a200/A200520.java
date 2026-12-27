package irvine.oeis.a200;

import irvine.oeis.PowerSquareObstruction;

/**
 * A200520 Least m&gt;0 such that n = y^2 - 10^x (mod m) has no solution, or 0 if no such m exists.
 * @author Gregory Morse
 */
public class A200520 extends PowerSquareObstruction {

  /** Construct the sequence. */
  public A200520() {
    super(10, true);
  }
}
