package irvine.oeis.a200;

import irvine.oeis.PowerSquareObstruction;

/**
 * A200514 Least m&gt;0 such that n = y^2 - 4^x (mod m) has no solution, or 0 if no such m exists.
 * @author Gregory Morse
 */
public class A200514 extends PowerSquareObstruction {

  /** Construct the sequence. */
  public A200514() {
    super(4, true);
  }
}
