package irvine.oeis.a200;

import irvine.oeis.PowerSquareObstruction;

/**
 * A200518 Least m&gt;0 such that n = y^2-8^x (mod m) has no solution, or 0 if no such m exists.
 * @author Gregory Morse
 */
public class A200518 extends PowerSquareObstruction {

  /** Construct the sequence. */
  public A200518() {
    super(8, true);
  }
}
