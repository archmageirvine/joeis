package irvine.oeis.a339;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.tree.NamedLeafTreeCounts;
import irvine.oeis.tree.NamedLeafTreeCounts.Mode;

/**
 * A339782 Number of homeomorphically irreducible leaf colored trees with n leaves of 2 colors.
 * @author Gregory Morse
 */
public class A339782 extends Sequence0 {
  private final NamedLeafTreeCounts mCounter = new NamedLeafTreeCounts(Mode.FREE);
  private int mN = -1;

  @Override
  public Z next() {
    return mCounter.any(++mN, 2);
  }
}
