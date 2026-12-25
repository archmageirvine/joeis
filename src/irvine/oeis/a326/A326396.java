package irvine.oeis.a326;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.tree.NamedLeafTreeCounts;
import irvine.oeis.tree.NamedLeafTreeCounts.Mode;

/**
 * A326396 Total number of colors in all series-reduced rooted trees with n leaves where colors span an initial interval of the color palette.
 * @author Gregory Morse
 */
public class A326396 extends Sequence1 {
  private final NamedLeafTreeCounts mCounter = new NamedLeafTreeCounts(Mode.ROOTED);
  private int mN = 0;

  @Override
  public Z next() {
    return mCounter.sum(++mN, true);
  }
}
