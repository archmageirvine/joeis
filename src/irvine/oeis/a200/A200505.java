package irvine.oeis.a200;

import irvine.oeis.PowerSquareObstruction;

/**
 * A200505 Least m&gt;0 such that n = 5^x-y^2 (mod m) has no solution, or 0 if no such m exists.
 * @author Gregory Morse
 */
public class A200505 extends PowerSquareObstruction {

  /** Construct the sequence. */
  public A200505() {
    super(5, false);
  }
}
