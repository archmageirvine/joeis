package irvine.oeis.a376;

import irvine.oeis.AdditiveSequence;
import irvine.oeis.DirectSequence;
import irvine.oeis.a060.A060130;

/**
 * A376886 The number of distinct factors of n of the form p^(k!), where p is a prime and k &gt;= 1, when the factorization is uniquely done using the factorial-base representation of the exponents in the prime factorization of n.
 * @author Gregory Morse
 */
public class A376886 extends AdditiveSequence {

  private static final DirectSequence A060130 = new A060130();

  /** Construct the sequence. */
  public A376886() {
    super(1, (p, e) -> A060130.a(e));
  }
}
