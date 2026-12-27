package irvine.oeis.a200;

import irvine.oeis.PowerSquareObstruction;

/**
 * A200506 Least m&gt;0 such that n = 6^x-y^2 (mod m) has no solution, or 0 if no such m exists.
 * @author Gregory Morse
 */
public class A200506 extends PowerSquareObstruction {

  /** Construct the sequence. */
  public A200506() {
    super(6, false);
  }
}
