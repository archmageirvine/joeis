package irvine.math.graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * A rooted tree decoded from its Matula-Goebel number. Each prime factor
 * contributes a branch whose Matula-Goebel number is the index of the prime.
 * @author Gregory Morse
 */
public final class MatulaTree {

  /** A vertex in the tree. */
  public static final class Node {
    private final Node mParent;
    private final int mLevel;
    private final List<Node> mChildren = new ArrayList<>();
    private final long mNumber;

    private Node(final long n, final Node parent) {
      mNumber = n;
      mParent = parent;
      mLevel = parent == null ? 0 : parent.mLevel + 1;
    }

    /** @return Matula-Goebel number of the subtree at this vertex */
    public long number() {
      return mNumber;
    }

    /** @return parent, or null at the root */
    public Node parent() {
      return mParent;
    }

    /** @return distance from the root */
    public int level() {
      return mLevel;
    }

    /** @return children of this vertex */
    public List<Node> children() {
      return Collections.unmodifiableList(mChildren);
    }

    /** @return number of children */
    public int outdegree() {
      return mChildren.size();
    }

    /** @return undirected degree */
    public int degree() {
      return outdegree() + (mParent == null ? 0 : 1);
    }

    /** @return true if this vertex has no children */
    public boolean isLeaf() {
      return mChildren.isEmpty();
    }

    /** @return number of vertices in this branch */
    public int size() {
      return 1 + mChildren.stream().mapToInt(Node::size).sum();
    }

    /** @return number of leaves in this branch */
    public long leaves() {
      return isLeaf() ? 1 : mChildren.stream().mapToLong(Node::leaves).sum();
    }

    /** @return number of subtrees of this branch containing its root */
    public Z subtrees() {
      Z product = Z.ONE;
      for (final Node child : mChildren) {
        product = product.multiply(child.subtrees().add(1));
      }
      return product;
    }

    /** @return Strahler number of this branch */
    public int strahler() {
      int max = 0;
      boolean repeated = false;
      for (final Node child : mChildren) {
        final int s = child.strahler();
        if (s > max) {
          max = s;
          repeated = false;
        } else if (s == max) {
          repeated = true;
        }
      }
      return isLeaf() || repeated ? max + 1 : max;
    }

    /** @return distance to the nearest descendant leaf */
    public int escape() {
      return isLeaf() ? 0 : 1 + mChildren.stream().mapToInt(Node::escape).min().getAsInt();
    }

    /**
     * Distance in the underlying undirected tree.
     * @param other another vertex of this tree
     * @return length of the unique path
     */
    public int distance(final Node other) {
      Node a = this;
      Node b = other;
      while (a != b) {
        if (a == null || b == null) {
          throw new IllegalArgumentException();
        }
        if (a.mLevel >= b.mLevel) {
          a = a.mParent;
        } else {
          b = b.mParent;
        }
      }
      return mLevel + other.mLevel - 2 * a.mLevel;
    }
  }

  private final List<Node> mNodes = new ArrayList<>();

  private Node build(final long n, final Node parent) {
    final Node v = new Node(n, parent);
    mNodes.add(v);
    if (n > 1) {
      final FactorSequence fs = Jaguar.factor(n);
      for (final Z p : fs.toZArray()) {
        final long child = Functions.PRIME_PI.l(p.longValueExact());
        for (int k = 0; k < fs.getExponent(p); ++k) {
          v.mChildren.add(build(child, v));
        }
      }
    }
    return v;
  }

  /**
   * Construct the tree.
   * @param n Matula-Goebel number
   */
  public MatulaTree(final long n) {
    if (n < 1) {
      throw new IllegalArgumentException();
    }
    build(n, null);
  }

  /** @return root vertex */
  public Node root() {
    return mNodes.get(0);
  }

  /** @return number of vertices */
  public int size() {
    return mNodes.size();
  }

  /** @return vertices in preorder */
  public Stream<Node> nodes() {
    return mNodes.stream();
  }

  /** @return number of leaves */
  public long leaves() {
    return nodes().filter(Node::isLeaf).count();
  }

  /** @return number of internal vertices */
  public long internal() {
    return size() - leaves();
  }

  /** @return maximum distance from the root */
  public int height() {
    return nodes().mapToInt(Node::level).max().getAsInt();
  }

  /**
   * Distances between unordered pairs of distinct vertices satisfying a predicate.
   * @param select vertex condition
   * @return distances
   */
  public IntStream distances(final Predicate<Node> select) {
    final Node[] v = nodes().filter(select).toArray(Node[]::new);
    return IntStream.range(0, v.length).flatMap(i -> IntStream.range(0, i).map(j -> v[i].distance(v[j])));
  }

  /** @return distances between all unordered pairs of distinct vertices */
  public IntStream distances() {
    return distances(v -> true);
  }

  /** @return product of subtree sizes */
  public Z treeFactorial() {
    return nodes().map(v -> Z.valueOf(v.size())).reduce(Z.ONE, Z::multiply);
  }

  /** @return order of the automorphism group fixing the root */
  public Z symmetryFactor() {
    Z product = Z.ONE;
    for (final Node v : mNodes) {
      // Equal branches are consecutive since construction groups prime factors.
      long previous = 0;
      int run = 0;
      for (final Node child : v.mChildren) {
        run = child.mNumber == previous ? run + 1 : 1;
        product = product.multiply(run);
        previous = child.mNumber;
      }
    }
    return product;
  }

  /** @return diameter */
  public int diameter() {
    return distances().max().orElse(0);
  }
}
