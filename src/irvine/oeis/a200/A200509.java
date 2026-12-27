package irvine.oeis.a200;

import irvine.oeis.PowerSquareObstruction;

/**
 * A200509 Least m&gt;0 such that n = 9^x-y^2 (mod m) has no solution, or 0 if no such m exists.
 * @author Gregory Morse
 */
public class A200509 extends PowerSquareObstruction {

  /** Construct the sequence. */
  public A200509() {
    super(9, false);
  }
}
