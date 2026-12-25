package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import java.util.function.Function;

import irvine.math.function.Functions;
import irvine.math.graph.MatulaTree;
import irvine.math.graph.MatulaTree.Node;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Irregular rows indexed by Matula numbers of rooted trees.
 * @author Gregory Morse
 */
public class MatulaTreeRows extends AbstractSequence {

  private final Function<MatulaTree, List<Z>> mRow;
  private Iterator<Z> mCurrent = List.<Z>of().iterator();
  private long mN;

  /**
   * Construct the array.
   * @param offset initial index
   * @param row function giving the row of a rooted tree
   */
  protected MatulaTreeRows(final int offset, final Function<MatulaTree, List<Z>> row) {
    super(offset);
    mN = offset - 1L;
    mRow = row;
  }

  @Override
  public Z next() {
    while (!mCurrent.hasNext()) {
      mCurrent = mRow.apply(new MatulaTree(++mN)).iterator();
    }
    return mCurrent.next();
  }

  /** List all connected subtrees containing the root, with multiplicity. */
  protected static List<Z> rootSubtrees(final Node root) {
    List<Z> result = List.of(Z.ONE);
    for (final Node child : root.children()) {
      final List<Z> choices = rootSubtrees(child);
      final List<Z> next = new ArrayList<>(result);
      for (final Z branch : choices) {
        final Z prime = Functions.PRIME.z(branch);
        for (final Z value : result) {
          next.add(value.multiply(prime));
        }
      }
      result = next;
    }
    return result;
  }

  /** List all connected subtrees, rooted at their topmost vertex. */
  protected static List<Z> subtrees(final MatulaTree tree) {
    final List<Z> result = new ArrayList<>();
    tree.nodes().forEach(v -> result.addAll(rootSubtrees(v)));
    Collections.sort(result);
    return result;
  }

  /** Encode the rooted tree obtained after deleting all degree-one vertices. */
  public static Z prune(final Node root) {
    return trim(root.outdegree() == 1 ? root.children().get(0) : root);
  }

  private static Z trim(final Node v) {
    Z result = Z.ONE;
    for (final Node child : v.children()) {
      if (!child.isLeaf()) {
        result = result.multiply(Functions.PRIME.z(trim(child)));
      }
    }
    return result;
  }

  /** Return successive pruning sizes in reverse order. */
  public static List<Z> pruningPartition(final MatulaTree tree) {
    final List<Z> result = new ArrayList<>();
    MatulaTree current = tree;
    while (current.size() > 2) {
      final MatulaTree next = new MatulaTree(prune(current.root()).longValueExact());
      result.add(Z.valueOf(current.size() - next.size()));
      current = next;
    }
    result.add(Z.valueOf(current.size()));
    Collections.reverse(result);
    return result;
  }

  private static Z encode(final Node v, final Node previous) {
    Z result = Z.ONE;
    if (v.parent() != null && v.parent() != previous) {
      result = result.multiply(Functions.PRIME.z(encode(v.parent(), v)));
    }
    for (final Node w : v.children()) {
      if (w != previous) {
        result = result.multiply(Functions.PRIME.z(encode(w, v)));
      }
    }
    return result;
  }

  /** List the distinct Matula numbers obtained by choosing each vertex as root. */
  public static List<Z> reroot(final MatulaTree tree) {
    final TreeSet<Z> result = new TreeSet<>();
    tree.nodes().forEach(v -> result.add(encode(v, null)));
    return new ArrayList<>(result);
  }
}
