package irvine.oeis.a200;

import irvine.oeis.PowerSquareObstruction;

/**
 * A200508 Least m&gt;0 such that n = 8^x-y^2 (mod m) has no solution, or 0 if no such m exists.
 * @author Gregory Morse
 */
public class A200508 extends PowerSquareObstruction {

  /** Construct the sequence. */
  public A200508() {
    super(8, false);
  }
}
