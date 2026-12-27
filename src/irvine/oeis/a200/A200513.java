package irvine.oeis.a200;

import irvine.oeis.PowerSquareObstruction;

/**
 * A200513 Least m&gt;0 such that n = y^2 - 3^x (mod m) has no solution, or 0 if no such m exists.
 * @author Gregory Morse
 */
public class A200513 extends PowerSquareObstruction {

  /** Construct the sequence. */
  public A200513() {
    super(3, true);
  }
}
