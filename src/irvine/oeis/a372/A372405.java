package irvine.oeis.a372;

import irvine.oeis.a001.A001694;
import irvine.oeis.transform.RestrictedPrimeExponentSequence;

/**
 * A372405 Exponentially powerful numbers whose prime factorization exponents are all powerful numbers &gt; 1.
 * @author Gregory Morse
 */
public class A372405 extends RestrictedPrimeExponentSequence {

  /** Construct the sequence. */
  public A372405() {
    super(1, new A001694().skip(1));
  }
}
