package irvine.oeis.tree;

import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * Rooted identity trees with colored leaves or colored non-root nodes.
 * @author Gregory Morse
 */
public class ColoredIdentityTreeSequence extends EulerTransform {

  private final int mColors;

  /**
   * Construct the sequence.
   * @param offset first index (0 or 1)
   * @param leaves number of choices for a singleton tree
   * @param colors number of colors added when a tree becomes a child
   */
  public ColoredIdentityTreeSequence(final int offset, final int leaves, final int colors) {
    super(offset);
    mColors = colors;
    mPreTerms = offset == 0 ? new Z[] {Z.ZERO, Z.valueOf(leaves)} : new Z[] {Z.valueOf(leaves)};
  }

  private Z children(final int n) {
    return (n == 1 ? mPreTerms[mPreTerms.length - 1] : mBs.get(n - 1)).multiply(mColors);
  }

  @Override
  protected Z advance() {
    // Each child is distinct: replace 1+x^k by (1-x^(2k))/(1-x^k).
    return (mN & 1) == 1 ? children(mN) : children(mN).subtract(children(mN / 2));
  }
}
