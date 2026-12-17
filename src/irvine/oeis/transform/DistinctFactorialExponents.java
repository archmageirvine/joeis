package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * Convert exponents of reciprocal Euler factors to exponents of
 * <code>1+x^n</code>, both scaled by <code>n!</code>.
 * @author Gregory Morse
 */
public class DistinctFactorialExponents extends Sequence1 {

  private final Sequence mSeq;
  private final List<Z> mTerms = new ArrayList<>();

  /**
   * Construct the transform.
   * @param seq factorial-scaled exponents of reciprocal factors starting at 1
   */
  public DistinctFactorialExponents(final Sequence seq) {
    mSeq = seq;
    mTerms.add(Z.ZERO);
  }

  @Override
  public Z next() {
    // 1+x^n = (1-x^(2n))/(1-x^n).
    final int n = mTerms.size();
    final Z b = mSeq.next();
    final Z a = (n & 1) == 1 ? b : b.add(mTerms.get(n / 2).multiply(Functions.FACTORIAL.z(n).divide(Functions.FACTORIAL.z(n / 2))));
    mTerms.add(a);
    return a;
  }
}
