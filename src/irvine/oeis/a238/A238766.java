package irvine.oeis.a238;

import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A238766 Number of ordered ways to write n = k + m (k &gt; 0 and m &gt; 0) such that prime(prime(k)) - prime(k) + 1, prime(prime(2*k+1)) - prime(2*k+1) + 1 and prime(prime(m)) - prime(m) + 1 are all prime.
 * @author Gregory Morse
 */
public class A238766 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A238766() {
    super(1, k -> k > 0 && A238756.isPrimeGapPlusOne(k) && A238756.isPrimeGapPlusOne(2L * k + 1),
      m -> m > 0 && A238756.isPrimeGapPlusOne(m));
  }
}
