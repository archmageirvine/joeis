package irvine.oeis.a136;

import java.util.function.BinaryOperator;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A136179 a(n) = Product_{k=1..d(n)-1} gcd(b(k), b(k+1)), where b(k) is the k-th positive divisor of n and d(n) is the number of positive divisors of n.
 * @author Gregory Morse
 */
public class A136179 extends Sequence1 {

  private final BinaryOperator<Z> mPair;
  private final BinaryOperator<Z> mCombine;
  private final Z mIdentity;
  private long mN;

  /**
   * Construct the sequence.
   * @param pair operation on adjacent divisors
   * @param combine operation on the results
   * @param identity identity of the combining operation
   */
  protected A136179(final BinaryOperator<Z> pair, final BinaryOperator<Z> combine, final Z identity) {
    mPair = pair;
    mCombine = combine;
    mIdentity = identity;
  }

  /** Construct the sequence. */
  public A136179() {
    this(Z::gcd, Z::multiply, Z.ONE);
  }

  @Override
  public Z next() {
    final Z[] d = Jaguar.factor(++mN).divisorsSorted();
    Z res = mIdentity;
    for (int k = 1; k < d.length; ++k) {
      res = mCombine.apply(res, mPair.apply(d[k - 1], d[k]));
    }
    return res;
  }
}
