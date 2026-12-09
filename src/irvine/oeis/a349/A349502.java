package irvine.oeis.a349;

import java.util.HashSet;
import java.util.List;

import irvine.math.ContinuedFractionUtils;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a099.A099377;

/**
 * A349502 Numbers k such that the continued fraction of the harmonic mean of the divisors of k contains distinct elements.
 * elements.
 * @author Gregory Morse
 */
public class A349502 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A349502() {
    super(1, 1, new A099377() {
      @Override
      protected Z select(final Q mean) {
        final List<Z> cf = ContinuedFractionUtils.continuedFraction(mean);
        return new HashSet<>(cf).size() == cf.size() ? Z.ONE : Z.ZERO;
      }
    }, Z::isOne);
  }
}
