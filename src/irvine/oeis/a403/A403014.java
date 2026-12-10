package irvine.oeis.a403;

import irvine.oeis.FiniteSequence;

/**
 * A403014 Numbers k such that lambda_k is divisible by a - 1 + a^(-1), where Sum_{k&gt;=0} lambda_k*q^k = Product_{j&gt;=1} (1 - q^j)/((1 - a*q^j)*(1 - q^j/a)) is the crank generating function.
 * @author Sean A. Irvine
 */
public class A403014 extends FiniteSequence {

  /** Construct the sequence. */
  public A403014() {
    super(1, FINITE, 1, 6, 8, 13, 14, 17, 19, 22, 23, 25, 33, 34, 37, 44, 46, 55, 58, 61, 82);
  }

  // Explicit calculation
//  private long mN = 0;
//  private final Series<Q> mS = Series.createProduct("(1 - x^(2*k))*(1 - x^(3*k))/(1 - x^(6*k))", 1, k -> k / 2);
//
//  @Override
//  public Z next() {
//    while (true) {
//      if (mS.coeff(++mN).isZero()) {
//        return Z.valueOf(mN);
//      }
//    }
//  }
}

