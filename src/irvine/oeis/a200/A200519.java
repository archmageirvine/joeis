package irvine.oeis.a200;

import irvine.oeis.PowerSquareObstruction;

/**
 * A200519 Least m&gt;0 such that n = y^2 - 9^x (mod m) has no solution, or 0 if no such m exists.
 * @author Gregory Morse
 */
public class A200519 extends PowerSquareObstruction {

  /** Construct the sequence. */
  public A200519() {
    super(9, true);
  }
}
