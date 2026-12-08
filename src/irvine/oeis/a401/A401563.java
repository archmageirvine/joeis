package irvine.oeis.a401;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A401563 E.g.f. A(x) satisfies: A(x) = x * exp( A(x) + A(x^2)/2! + A(x^3)/3! + A(x^4)/4! + ... ).
 * @author Gregory Morse
 */
public class A401563 extends Sequence0 {

  /** Construct the sequence. */
  public A401563() {
    this(true);
  }

  private final boolean mDivideByFactorial;
  private final List<Z> mB = new ArrayList<>();
  private final List<Z> mExponent = new ArrayList<>(List.of(Z.ZERO));
  private int mN = -1;

  /**
   * Construct a sequence with E.g.f. A = x*exp(Sum_{k &gt;= 1} A(x^k)/w(k)).
   * @param divideByFactorial true for w(k)=k!, false for w(k)=1
   */
  protected A401563(final boolean divideByFactorial) {
    mDivideByFactorial = divideByFactorial;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ZERO;
    }
    final int n = mN - 1;
    if (n == 0) {
      mB.add(Z.ONE);
      return Z.ONE;
    }
    // Work with n! times the coefficients of A/x and its exponent.
    final Z factorial = Functions.FACTORIAL.z(n);
    Z exponent = Z.ZERO;
    for (final Z divisor : Jaguar.factor(n).divisors()) {
      final int k = divisor.intValueExact();
      final int r = n / k - 1;
      Z denominator = Functions.FACTORIAL.z(r);
      if (mDivideByFactorial) {
        denominator = denominator.multiply(Functions.FACTORIAL.z(k));
      }
      exponent = exponent.add(factorial.divide(denominator).multiply(mB.get(r)));
    }
    mExponent.add(exponent);
    Z total = Z.ZERO;
    Z binomial = Z.ONE;
    for (int j = 1; j <= n; ++j) {
      total = total.add(binomial.multiply(mExponent.get(j)).multiply(mB.get(n - j)));
      binomial = binomial.multiply(n - j).divide(j);
    }
    mB.add(total);
    return total.multiply(mN);
  }
}
