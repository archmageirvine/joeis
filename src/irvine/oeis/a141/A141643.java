package irvine.oeis.a141;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.prime.AbundancySequence;

/**
 * A141643 Numbers k such that sigma(k)/k = 5/2.
 * @author Georg Fischer
 */
public class A141643 extends AbundancySequence {

  @Override
  protected void generate(final Z limit) {
    include(new Q(5, 2), limit);
  }
}
