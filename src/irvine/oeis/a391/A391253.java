package irvine.oeis.a391;

import irvine.factor.factor.Jaguar;
import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;
import irvine.oeis.base.CarrylessDigitArithmetic;

/**
 * A391253 Odd semiprimes p*q such that either p*q = A048720(p,x) or p*q = A048720(q,x) for some x, where A048720 is the carryless binary multiplication.
 * @author Gregory Morse
 */
public class A391253 extends FilterSequence {

  /** Conditions on the two prime factors. */
  protected enum Test {
    /** One prime divides the semiprime in the digit polynomial ring. */
    DIVIDES,
    /** Neither prime divides the semiprime in the digit polynomial ring. */
    NEITHER,
    /** The carryless product of the primes is their ordinary product. */
    PRODUCT
  }

  private static boolean divides(final Z n, final Z d, final int base) {
    return base == 2 ? BinaryPolynomial.divideAndRemainder(n, d)[1].isZero()
      : CarrylessDigitArithmetic.dividesTernary(n, d);
  }

  private static boolean select(final Z n, final int min, final int base, final Test test) {
    final Z[] primes = Jaguar.factor(n).toZArray();
    final Z p = primes[0];
    final Z q = primes[primes.length - 1];
    if (p.compareTo(Z.valueOf(min)) < 0) {
      return false;
    }
    if (test == Test.PRODUCT) {
      return CarrylessDigitArithmetic.multiply(base, p, q.longValueExact()).equals(n);
    }
    return (divides(n, p, base) || (!p.equals(q) && divides(n, q, base))) == (test == Test.DIVIDES);
  }

  /** Construct the sequence. */
  public A391253() {
    this(3, 2, Test.DIVIDES);
  }

  /**
   * Choose the prime bound and digit polynomial condition.
   * @param min least permitted prime factor
   * @param base digit base
   * @param test condition to apply
   */
  protected A391253(final int min, final int base, final Test test) {
    super(1, new A001358(), n -> select(n, min, base, test));
  }
}
