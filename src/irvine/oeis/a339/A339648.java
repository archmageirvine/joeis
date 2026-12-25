package irvine.oeis.a339;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.tree.NamedLeafTreeCounts;
import irvine.oeis.tree.NamedLeafTreeCounts.Mode;

/**
 * A339648 Number of series reduced trees with n nodes and integer labeled leaves covering an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A339648 extends Sequence1 {
  private final NamedLeafTreeCounts mCounter = new NamedLeafTreeCounts(Mode.VERTICES);
  private int mN = 0;

  @Override
  public Z next() {
    return mCounter.sum(++mN, false);
  }
}
