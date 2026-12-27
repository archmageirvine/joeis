package irvine.oeis.a200;

import irvine.oeis.PowerSquareObstruction;

/**
 * A200517 Least m&gt;0 such that n = y^2 - 7^x (mod m) has no solution, or 0 if no such m exists.
 * @author Gregory Morse
 */
public class A200517 extends PowerSquareObstruction {

  /** Construct the sequence. */
  public A200517() {
    super(7, true);
  }
}
