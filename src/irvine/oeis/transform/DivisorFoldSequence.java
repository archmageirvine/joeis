package irvine.oeis.transform;

import java.util.function.BiFunction;
import java.util.function.BinaryOperator;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Combine a function of n and each of its divisors in increasing divisor order.
 * @author Gregory Morse
 */
public class DivisorFoldSequence extends AbstractSequence {

  private final Z mIdentity;
  private final BinaryOperator<Z> mCombine;
  private final BiFunction<Z, Z, Z> mTerm;
  private Z mN;

  /**
   * Construct the sequence.
   * @param offset first positive argument
   * @param identity initial value
   * @param combine operation combining contributions
   * @param term contribution of a divisor of the argument
   */
  public DivisorFoldSequence(final int offset, final Z identity, final BinaryOperator<Z> combine, final BiFunction<Z, Z, Z> term) {
    super(offset);
    mN = Z.valueOf(offset - 1);
    mIdentity = identity;
    mCombine = combine;
    mTerm = term;
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    Z res = mIdentity;
    for (final Z d : Jaguar.factor(mN).divisorsSorted()) {
      res = mCombine.apply(res, mTerm.apply(mN, d));
    }
    return res;
  }
}
