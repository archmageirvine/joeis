package irvine.oeis.a107;

import irvine.oeis.GaussianPrimeNearIndex;

/**
 * A107629 The present sequence depends on the index k of a Gaussian prime a + bi in A103431. Such an index k is a term of this sequence when an integer multiplier m exists such that m*norm(a+bi) lies in an interval of length 1 around the index k of a+bi in A103431: k - 1/2 &lt; m*norm(a+bi) &lt; k + 1/2.
 * @author Gregory Morse
 */
public class A107629 extends GaussianPrimeNearIndex {

  /** Construct the sequence. */
  public A107629() {
    super(false);
  }
}
