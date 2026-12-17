package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import java.util.stream.LongStream;

import irvine.math.function.Functions;
import irvine.math.graph.MatulaTree;

/**
 * Matula-Goebel numbers subject to a local condition at every vertex.
 * A branch is identified by its Matula-Goebel number, so equality,
 * divisibility and common factors test equality, containment and overlap
 * of the corresponding multisets of subbranches.
 * @author Gregory Morse
 */
public class MatulaBranchSequence extends FilterNumberSequence {

  protected MatulaBranchSequence(final Predicate<MatulaTree.Node> condition) {
    this(t -> true, condition);
  }

  protected MatulaBranchSequence(final Predicate<MatulaTree> tree, final Predicate<MatulaTree.Node> condition) {
    super(1, 1, n -> {
      final MatulaTree t = new MatulaTree(n);
      return tree.test(t) && t.nodes().allMatch(condition);
    });
  }

  protected static LongStream branches(final MatulaTree.Node v) {
    return v.children().stream().mapToLong(MatulaTree.Node::number);
  }

  protected static boolean identity(final MatulaTree.Node v) {
    return branches(v).distinct().count() == v.outdegree();
  }

  protected static boolean semiIdentity(final MatulaTree.Node v) {
    return branches(v).filter(k -> k != 1).distinct().count() == branches(v).filter(k -> k != 1).count();
  }

  protected static boolean semiReduced(final MatulaTree.Node v) {
    return v.outdegree() != 1 || v.children().get(0).isLeaf();
  }

  protected static boolean disjoint(final MatulaTree.Node v) {
    final long[] a = branches(v).distinct().toArray();
    for (int i = 0; i < a.length; ++i) {
      for (int j = 0; j < i; ++j) {
        if (Functions.GCD.l(a[i], a[j]) != 1) {
          return false;
        }
      }
    }
    return true;
  }

  protected static boolean stable(final MatulaTree.Node v) {
    final long[] a = branches(v).distinct().sorted().toArray();
    for (int i = 0; i < a.length; ++i) {
      for (int j = 0; j < i; ++j) {
        if (a[i] % a[j] == 0) {
          return false;
        }
      }
    }
    return true;
  }

  protected static boolean coprime(final MatulaTree.Node v) {
    return branches(v).reduce((a, b) -> Functions.GCD.l(a, b)).orElse(1) == 1;
  }

  protected static int[] multiplicities(final MatulaTree.Node v) {
    final Map<Long, Integer> counts = new HashMap<>();
    for (final MatulaTree.Node child : v.children()) {
      counts.merge(child.number(), 1, Integer::sum);
    }
    return counts.values().stream().mapToInt(Integer::intValue).toArray();
  }

  protected static boolean uniformPower(final MatulaTree.Node v) {
    final int[] counts = multiplicities(v);
    return counts.length == 0 || counts[0] > 1 && Arrays.stream(counts).allMatch(k -> k == counts[0]);
  }

  protected static boolean aperiodic(final MatulaTree.Node v) {
    int gcd = 0;
    for (final int count : multiplicities(v)) {
      gcd = Functions.GCD.i(gcd, count);
    }
    return gcd <= 1;
  }

  protected static boolean transitive(final MatulaTree.Node v) {
    return v.children().stream().allMatch(c -> branches(c).allMatch(k -> branches(v).anyMatch(b -> b == k)));
  }

  protected static boolean avoids(final MatulaTree.Node root, final MatulaTree.Node v) {
    for (final MatulaTree.Node child : v.children()) {
      if (branches(root).anyMatch(b -> b == child.number()) || !avoids(root, child)) {
        return false;
      }
    }
    return true;
  }

  protected static boolean distinctNonleaves(final MatulaTree tree) {
    return tree.nodes().filter(v -> !v.isLeaf()).mapToLong(MatulaTree.Node::number).distinct().count() == tree.internal();
  }
}
