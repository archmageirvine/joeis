package irvine.oeis.a200;

import irvine.oeis.PowerSquareObstruction;

/**
 * A200507 Least m&gt;0 such that n = 7^x-y^2 (mod m) has no solution, or 0 if no such m exists.
 * @author Gregory Morse
 */
public class A200507 extends PowerSquareObstruction {

  /** Construct the sequence. */
  public A200507() {
    super(7, false);
  }
}
