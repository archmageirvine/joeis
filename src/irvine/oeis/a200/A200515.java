package irvine.oeis.a200;

import irvine.oeis.PowerSquareObstruction;

/**
 * A200515 Least m&gt;0 such that n = y^2 - 5^x (mod m) has no solution, or 0 if no such m exists.
 * @author Gregory Morse
 */
public class A200515 extends PowerSquareObstruction {

  /** Construct the sequence. */
  public A200515() {
    super(5, true);
  }
}
