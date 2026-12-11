package irvine.oeis.a280;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A280506 Nonpalindromic part of n in base 2 (with carryless GF(2)[X] factorization): a(n) = A280500(n,A280505(n)).
 * @author Gregory Morse
 */
public class A280506 extends PairTransformSequence {

  /** Construct the sequence. */
  public A280506() {
    super(1, new A000027(), new A280505(), (k, n, g) -> BinaryPolynomial.divideAndRemainder(n, g)[0]);
  }
}
