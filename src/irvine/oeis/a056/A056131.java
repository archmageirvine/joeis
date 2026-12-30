package irvine.oeis.a056;

import irvine.oeis.SquareSumRuns;

/**
 * A056131 Sequence A001033 gives the numbers n such that the sum of the squares of n consecutive odd numbers x^2 + (x+2)^2 + ... +(x+2n-2)^2 = k^2 for some integer k. For each n, this sequence gives the least value of x.
 * @author Gregory Morse
 */
public class A056131 extends SquareSumRuns {

  /** Construct the sequence. */
  public A056131() {
    super(true, 1);
  }
}
