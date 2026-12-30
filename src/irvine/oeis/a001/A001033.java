package irvine.oeis.a001;

import irvine.oeis.SquareSumRuns;

/**
 * A001033 Numbers n such that the sum of the squares of n consecutive positive odd numbers x^2 + (x+2)^2 + ... + (x+2n-2)^2 = k^2 for some integer k. The least values of x and k for each n are in A056131 and A056132, respectively.
 * @author Gregory Morse
 */
public class A001033 extends SquareSumRuns {

  /** Construct the sequence. */
  public A001033() {
    super(true, 0);
  }
}
