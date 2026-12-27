package irvine.oeis.a200;

import irvine.oeis.PowerSquareObstruction;

/**
 * A200512 Least m&gt;0 such that n = y^2 - 2^x (mod m) has no solution, or 0 if no such m exists.
 * @author Gregory Morse
 */
public class A200512 extends PowerSquareObstruction {

  /** Construct the sequence. */
  public A200512() {
    super(2, true);
  }
}
