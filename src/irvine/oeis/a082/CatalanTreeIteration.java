package irvine.oeis.a082;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.CatalanTreeRanks;
import irvine.oeis.a057.A057117;

/**
 * Encoded Catalan tree orbits under the transformations of A122227 and A122237.
 * @author Gregory Morse
 */
public class CatalanTreeIteration extends AbstractSequence {

  /** Tree transformations before adding a stem. */
  public enum Mode {
    /** Convert the breadth-first encoding to depth-first. */
    BREADTH_FIRST,
    /** Reflect after the preorder bijection of A082356. */
    REFLECTED_PREORDER
  }

  private final Mode mMode;
  private Z mTree;

  /**
   * Construct the encoded orbit.
   * @param offset output offset
   * @param seed initial Catalan rank
   * @param mode underlying tree transformation
   */
  public CatalanTreeIteration(final int offset, final long seed, final Mode mode) {
    super(offset);
    mTree = CatalanTreeRanks.unrank(Z.valueOf(seed));
    mMode = mode;
  }

  /**
   * Apply the transformation of A122227 to the tree encoding.
   * @param tree encoded tree
   * @return transformed tree
   */
  public static Z breadthFirst(final Z tree) {
    return addStem(A057117.bfsToDfs(tree));
  }

  private static Z addStem(final Z tree) {
    return tree.setBit(tree.bitLength()).multiply2();
  }

  private static class Node {
    private Node mLeft;
    private Node mRight;
  }

  private static Node read(final Z tree, final int[] bit) {
    final int k = bit[0]--;
    if (k < 0 || !tree.testBit(k)) {
      return null;
    }
    final Node t = new Node();
    t.mLeft = read(tree, bit);
    t.mRight = read(tree, bit);
    return t;
  }

  private static void preorder(final Node t) {
    if (t != null) {
      final Node left = t.mLeft;
      if (left != null) {
        // A082352 sends ((a,b),c) to (a,(b,c)), then swaps if a is a leaf.
        t.mLeft = left.mLeft;
        left.mLeft = left.mRight;
        left.mRight = t.mRight;
        t.mRight = left;
        if (t.mLeft == null) {
          t.mLeft = left;
          t.mRight = null;
        }
      }
      preorder(t.mLeft);
      preorder(t.mRight);
    }
  }

  private static void mirror(final Node t, final StringBuilder bits) {
    if (t == null) {
      bits.append('0');
    } else {
      bits.append('1');
      mirror(t.mRight, bits);
      mirror(t.mLeft, bits);
    }
  }

  private static Z reflectedPreorder(final Z tree) {
    final Node t = read(tree, new int[] {tree.bitLength() - 1});
    preorder(t);
    final StringBuilder bits = new StringBuilder("1"); // the additional stem
    mirror(t, bits); // includes the implicit final zero
    return new Z(bits, 2);
  }

  @Override
  public Z next() {
    final Z t = mTree;
    mTree = mMode == Mode.BREADTH_FIRST ? breadthFirst(t) : reflectedPreorder(t);
    return t;
  }
}
