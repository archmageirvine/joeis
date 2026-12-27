package irvine.oeis.a316;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.tree.NamedLeafTreeCounts;
import irvine.oeis.tree.NamedLeafTreeCounts.Mode;

/**
 * A316653 Number of series-reduced rooted identity trees with n leaves spanning an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A316653 extends Sequence1 {
  private final NamedLeafTreeCounts mCounter = new NamedLeafTreeCounts(Mode.IDENTITY);
  private int mN = 0;

  @Override
  public Z next() {
    return mCounter.sum(++mN, false);
  }
}
