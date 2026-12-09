package irvine.oeis.a349;

import java.util.List;

import irvine.math.ContinuedFractionUtils;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a099.A099377;

/**
 * A349477 Numbers k such that the sequence of elements of the continued fraction of the harmonic mean of the divisors of k is palindromic.
 * divisors of k is palindromic.
 * @author Gregory Morse
 */
public class A349477 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A349477() {
    super(1, 1, new A099377() {
      @Override
      protected Z select(final Q mean) {
        final List<Z> cf = ContinuedFractionUtils.continuedFraction(mean);
        for (int j = 0; j < cf.size() / 2; ++j) {
          if (!cf.get(j).equals(cf.get(cf.size() - j - 1))) {
            return Z.ZERO;
          }
        }
        return Z.ONE;
      }
    }, Z::isOne);
  }
}
