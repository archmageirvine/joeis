package irvine.oeis.a339;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.tree.NamedLeafTreeCounts;
import irvine.oeis.tree.NamedLeafTreeCounts.Mode;

/**
 * A339786 Number of homeomorphically irreducible leaf colored trees with n leaves using exactly 3 colors.
 * @author Gregory Morse
 */
public class A339786 extends Sequence1 {
  private final NamedLeafTreeCounts mCounter = new NamedLeafTreeCounts(Mode.FREE);
  private int mN = 0;

  @Override
  public Z next() {
    return mCounter.exact(++mN, 3);
  }
}
