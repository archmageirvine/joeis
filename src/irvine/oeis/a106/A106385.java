package irvine.oeis.a106;

import irvine.oeis.GaussianPrimeSumDivisor;

/**
 * A106385 Consider the Gaussian primes of the first quadrant a+bi, with a&gt;0, b&gt;=0, ordered as a sequence by the size of the norm and the size of a, as defined in A103431. The sum of these primes up to a+bi is divisible by a+bi. a(n) is the real part a of such a+bi.
 * @author Gregory Morse
 */
public class A106385 extends GaussianPrimeSumDivisor {

  /** Construct the sequence. */
  public A106385() {
    super(false);
  }
}
