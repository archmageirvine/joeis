package irvine.oeis.a175;

import java.util.function.BinaryOperator;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A175067 a(n) is the sum of perfect divisors of n, where a perfect divisor of n is a divisor d such that d^k = n for some k &gt;= 1.
 * @author Gregory Morse
 */
public class A175067 extends Sequence1 {

  private final BinaryOperator<Z> mOp;
  private Z mN = Z.ZERO;

  /**
   * Construct the sequence.
   * @param op operation for combining perfect divisors
   */
  protected A175067(final BinaryOperator<Z> op) {
    mOp = op;
  }

  /** Construct the sequence. */
  public A175067() {
    this(Z::add);
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    Z res = mN;
    for (int k = 2; k < mN.bitLength(); ++k) {
      final Z d = mN.root(k);
      if (d.pow(k).equals(mN)) {
        res = mOp.apply(res, d);
      }
    }
    return res;
  }
}
