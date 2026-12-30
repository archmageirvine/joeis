package irvine.oeis;

import java.util.function.UnaryOperator;

import irvine.lisp.SExpression;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a014.A014486;
import irvine.oeis.a057.A057162;
import irvine.oeis.a072.A072796;
import irvine.oeis.a072.A072797;
import irvine.oeis.a073.A073269;

/**
 * Signature permutations of Catalan automorphisms.
 * The local rules are Antti Karttunen's rows 0 through 21 of A089840.
 * @author Gregory Morse
 */
public class CatalanTreePermutation extends A014486 {

  /** Recursion schemes applied to the local automorphism. */
  protected enum Traversal {
    /** The local rule alone. */
    LOCAL,
    /** ENIPS of SPINE. */
    ENIPS_SPINE,
    /** SPINE of ENIPS. */
    SPINE_ENIPS,
    /** FORK of ENIPS. */
    FORK_ENIPS,
    /** KROF of SPINE. */
    KROF_SPINE,
    /** Depth-first in-order. */
    INORDER,
    /** Reverse depth-first in-order. */
    REDRONI,
    /** ENIPS of reflected SPINE. */
    ENIPS_REFLECTED_SPINE,
    /** SPINE of reflected ENIPS. */
    SPINE_REFLECTED_ENIPS,
    /** Binary preorder. */
    FORK,
    /** Binary postorder. */
    KROF,
    /** Preorder along the right branch. */
    SPINE,
    /** Postorder along the right branch. */
    ENIPS,
    /** Preorder of the ordered tree. */
    DEEPEN,
    /** Postorder of the ordered tree. */
    NEPEED,
    /** Binary preorder applied twice. */
    FORK_FORK,
    /** Binary postorder applied twice. */
    KROF_KROF,
    /** Apply at the root, then recurse down cdr followed by car. */
    RIGHT_LEFT_PREORDER,
    /** Recurse down cdr followed by car before applying at the root. */
    RIGHT_LEFT_POSTORDER
  }

  // Subtree orders for the two-node clauses of A089840, grouped by source
  // and destination shape. Within each group, a, b, c are the original leaves.
  private static final String[] RIGHT_TO_RIGHT = {"bac", "acb", "bca", "cba", "cab"};
  private static final String[] LEFT_TO_LEFT = {"bac", "acb", "bca", "cba", "cab"};
  private static final String[] RIGHT_TO_LEFT = {"abc", "bac", "acb", "cba", "cab"};
  private static final String[] LEFT_TO_RIGHT = {"abc", "bac", "acb", "bca", "cba"};

  private final UnaryOperator<SExpression> mTransform;

  /**
   * Construct the signature permutation.
   * @param row row of A089840
   * @param traversal recursion scheme
   */
  protected CatalanTreePermutation(final int row, final Traversal traversal) {
    this(s -> local(row, s), traversal);
  }

  /**
   * Construct the signature permutation from a local tree transformation.
   * @param local non-recursive tree automorphism
   * @param traversal recursion scheme
   */
  protected CatalanTreePermutation(final UnaryOperator<SExpression> local, final Traversal traversal) {
    final UnaryOperator<SExpression> spine = s -> traverse(local, s, false, false, false, true);
    final UnaryOperator<SExpression> enips = s -> traverse(local, s, false, true, false, false);
    switch (traversal) {
      case LOCAL:
        mTransform = local;
        break;
      case ENIPS_SPINE:
        mTransform = s -> traverse(spine, s, false, true, false, false);
        break;
      case SPINE_ENIPS:
        mTransform = s -> traverse(enips, s, false, false, false, true);
        break;
      case FORK_ENIPS:
        mTransform = s -> traverse(enips, s, false, false, true, true);
        break;
      case KROF_SPINE:
        mTransform = s -> traverse(spine, s, true, true, false, false);
        break;
      case INORDER:
        mTransform = s -> traverse(local, s, true, false, false, true);
        break;
      case REDRONI:
        mTransform = s -> traverse(local, s, false, true, true, false);
        break;
      case ENIPS_REFLECTED_SPINE:
        mTransform = s -> traverse(t -> reflect(spine.apply(reflect(t))), s, false, true, false, false);
        break;
      case SPINE_REFLECTED_ENIPS:
        mTransform = s -> traverse(t -> reflect(enips.apply(reflect(t))), s, false, false, false, true);
        break;
      case FORK:
        mTransform = s -> traverse(local, s, false, false, true, true);
        break;
      case KROF:
        mTransform = s -> traverse(local, s, true, true, false, false);
        break;
      case SPINE:
        mTransform = spine;
        break;
      case ENIPS:
        mTransform = enips;
        break;
      case DEEPEN:
        mTransform = s -> orderedTree(local, s, true);
        break;
      case NEPEED:
        mTransform = s -> orderedTree(local, s, false);
        break;
      case FORK_FORK:
        mTransform = s -> traverse(t -> traverse(local, t, false, false, true, true), s, false, false, true, true);
        break;
      case KROF_KROF:
        mTransform = s -> traverse(t -> traverse(local, t, true, true, false, false), s, true, true, false, false);
        break;
      case RIGHT_LEFT_PREORDER:
        mTransform = s -> rightLeft(local, s, true);
        break;
      case RIGHT_LEFT_POSTORDER:
        mTransform = s -> rightLeft(local, s, false);
        break;
      default:
        throw new IllegalArgumentException();
    }
  }

  // Extract alternate bits, starting with the low bit.
  private static int compact(int v) {
    int result = 0;
    for (int bit = 1; v != 0; bit <<= 1, v >>>= 2) {
      result |= (v & 1) * bit;
    }
    return result;
  }

  /**
   * Decode a row of Karttunen's table of type B bijections.
   * @param row zero-based row of A073200
   * @return the corresponding tree transformation
   */
  public static UnaryOperator<SExpression> typeB(final int row) {
    if (row == 0) {
      return SExpression::exch;
    }
    if (row == 1) {
      return A072796::s072796;
    }
    if ((row & 1) != 0) {
      // Undo the bit interleaving of twice the compressed left index and the right index.
      final int k = compact(row >>> 2);
      final UnaryOperator<SExpression> left = typeB(k < 2 ? k : 2 * (k - 1));
      final UnaryOperator<SExpression> right = typeB(compact(row >>> 1));
      return t -> left.apply(right.apply(t));
    }
    final UnaryOperator<SExpression> f = typeB((row - 2) / 10);
    final int mode = (row - 2) / 2 % 5;
    return t -> traverse(f, t, mode == 1 || mode == 4, mode == 1 || mode == 3, mode == 0, mode == 0 || mode == 2 || mode == 4);
  }

  private static SExpression reflect(final SExpression s) {
    return SExpression.binexp2pars(A057162.reflectBinTree(s.toZ()));
  }

  private static SExpression traverse(final UnaryOperator<SExpression> f, final SExpression s,
                                      final boolean beforeLeft, final boolean beforeRight,
                                      final boolean afterLeft, final boolean afterRight) {
    if (!s.isPair()) {
      return s;
    }
    final SExpression t = f.apply(SExpression.cons(
      beforeLeft ? traverse(f, s.car(), beforeLeft, beforeRight, afterLeft, afterRight) : s.car(),
      beforeRight ? traverse(f, s.cdr(), beforeLeft, beforeRight, afterLeft, afterRight) : s.cdr()));
    return SExpression.cons(
      afterLeft ? traverse(f, t.car(), beforeLeft, beforeRight, afterLeft, afterRight) : t.car(),
      afterRight ? traverse(f, t.cdr(), beforeLeft, beforeRight, afterLeft, afterRight) : t.cdr());
  }

  private static SExpression orderedChildren(final UnaryOperator<SExpression> f, final SExpression s, final boolean before) {
    return s.isPair() ? SExpression.cons(orderedTree(f, s.car(), before), orderedChildren(f, s.cdr(), before)) : s;
  }

  private static SExpression orderedTree(final UnaryOperator<SExpression> f, final SExpression s, final boolean before) {
    if (!s.isPair()) {
      return s;
    }
    // A cdr follows the child list; only a car starts a new ordered subtree.
    final SExpression t = orderedChildren(f, before ? f.apply(s) : s, before);
    return before ? t : f.apply(t);
  }

  private static SExpression rightLeft(final UnaryOperator<SExpression> f, final SExpression s, final boolean before) {
    if (!s.isPair()) {
      return s;
    }
    final SExpression t = before ? f.apply(s) : s;
    final SExpression r = t.cdr().isPair()
      ? SExpression.cons(t.car(), SExpression.cons(rightLeft(f, t.cdr().car(), before), t.cdr().cdr()))
      : t;
    return before ? r : f.apply(r);
  }

  /**
   * Return the number of root children of the ordered tree.
   * @param s root children as an S-expression
   * @return root degree
   */
  protected static int rootDegree(SExpression s) {
    int degree = 0;
    while (s.isPair()) {
      ++degree;
      s = s.cdr();
    }
    return degree;
  }

  /**
   * Apply a non-recursive automorphism from the supported rows of A089840.
   * @param row row of A089840
   * @param s tree
   * @return transformed tree
   */
  protected static SExpression local(final int row, final SExpression s) {
    if (row == 0 || !s.isPair()) {
      return s;
    }
    switch (row) {
      case 1:
        return s.exch();
      case 2:
        return A072796.s072796(s);
      case 8:
        return A072797.s072797(s);
      case 14:
        return A073269.s073269(s);
      default:
        break;
    }
    final boolean sourceLeft = row >= 17 || row >= 7 && row <= 11;
    final boolean targetLeft = row >= 7 && row <= 16;
    final SExpression branch = sourceLeft ? s.car() : s.cdr();
    if (!branch.isPair()) {
      return row >= 12 ? s.exch() : s;
    }
    final SExpression[] leaves = sourceLeft
      ? new SExpression[] {branch.car(), branch.cdr(), s.cdr()}
      : new SExpression[] {s.car(), branch.car(), branch.cdr()};
    final String order;
    if (row <= 6) {
      order = RIGHT_TO_RIGHT[row - 2];
    } else if (row <= 11) {
      order = LEFT_TO_LEFT[row - 7];
    } else if (row <= 16) {
      order = RIGHT_TO_LEFT[row - 12];
    } else {
      order = LEFT_TO_RIGHT[row - 17];
    }
    final SExpression a = leaves[order.charAt(0) - 'a'];
    final SExpression b = leaves[order.charAt(1) - 'a'];
    final SExpression c = leaves[order.charAt(2) - 'a'];
    return targetLeft ? SExpression.cons(SExpression.cons(a, b), c) : SExpression.cons(a, SExpression.cons(b, c));
  }

  @Override
  public Z next() {
    return Functions.GLOBAL_CATALAN_RANK.z(mTransform.apply(SExpression.binexp2pars(super.next())).toZ());
  }
}
