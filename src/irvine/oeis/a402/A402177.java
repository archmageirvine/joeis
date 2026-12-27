package irvine.oeis.a402;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A402177 Number of distinct polynomials obtained after n steps starting from P(x) = 1 and repeatedly applying either P -&gt; x*(x*P)' or P -&gt; P(0) + Integral_{t=0..x} ((P(t) - P(0))/t) dt.
 * @author Sean A. Irvine
 */
public class A402177 extends Sequence0 {

  // Every polynomial is c*x^k. The two operations change (c,k) into
  // ((k+1)*c,k+1) and (c/k,k) respectively, leaving the constant alone
  // in the latter case. Store sets of positive rationals as shared trees
  // indexed by prime exponents, starting at the largest prime.
  private static final class Node {
    private final int mPrime;
    private final int mLow;
    private final Node[] mChildren;
    private final int mHash;
    private Z mSize;

    private Node(final int prime, final int low, final Node... children) {
      mPrime = prime;
      mLow = low;
      mChildren = children;
      int hash = 31 * prime + low;
      for (final Node child : children) {
        hash = 31 * hash + System.identityHashCode(child);
      }
      mHash = hash;
    }

    private Z size() {
      if (mSize == null) {
        mSize = mPrime == 1 ? Z.ONE : Z.ZERO;
        for (final Node child : mChildren) {
          if (child != null) {
            mSize = mSize.add(child.size());
          }
        }
      }
      return mSize;
    }

    @Override
    public int hashCode() {
      return mHash;
    }

    @Override
    public boolean equals(final Object obj) {
      if (!(obj instanceof Node)) {
        return false;
      }
      final Node other = (Node) obj;
      if (mPrime != other.mPrime || mLow != other.mLow || mChildren.length != other.mChildren.length) {
        return false;
      }
      for (int i = 0; i < mChildren.length; ++i) {
        if (mChildren[i] != other.mChildren[i]) {
          return false;
        }
      }
      return true;
    }
  }

  private final Map<Node, Node> mNodes = new HashMap<>();
  private final Map<Node, Node> mScaled = new IdentityHashMap<>();
  private final Map<Node, Map<Node, Node>> mUnions = new IdentityHashMap<>();
  private Node[] mSets = new Node[0];

  private Node intern(final Node node) {
    final Node prev = mNodes.putIfAbsent(node, node);
    return prev == null ? node : prev;
  }

  private void retain(final Node node) {
    if (node != null && mNodes.putIfAbsent(node, node) == null) {
      for (final Node child : node.mChildren) {
        retain(child);
      }
    }
  }

  private Node union(final Node a, final Node b) {
    if (a == null || a == b) {
      return b;
    }
    if (b == null) {
      return a;
    }
    if (a.mPrime < b.mPrime) {
      return union(b, a);
    }
    final Map<Node, Node> cache = mUnions.computeIfAbsent(a, k -> new IdentityHashMap<>(2));
    final Node prev = cache.get(b);
    if (prev != null) {
      return prev;
    }
    final boolean same = a.mPrime == b.mPrime;
    final int start = same ? b.mLow : 0;
    final int end = same ? b.mLow + b.mChildren.length : 1;
    final int lo = Math.min(a.mLow, start);
    final int hi = Math.max(a.mLow + a.mChildren.length, end);
    final Node[] children = new Node[hi - lo];
    System.arraycopy(a.mChildren, 0, children, a.mLow - lo, a.mChildren.length);
    for (int i = start; i < end; ++i) {
      children[i - lo] = union(children[i - lo], same ? b.mChildren[i - start] : b);
    }
    final Node result = intern(new Node(a.mPrime, lo, children));
    cache.put(b, result);
    return result;
  }

  private Node shift(final Node a, final int[] powers, final int p) {
    if (p < 2) {
      return a;
    }
    final int power = powers[p];
    final Node prev = p <= a.mPrime ? mScaled.get(a) : null;
    if (prev != null) {
      return prev;
    }
    final Node result;
    int next = p;
    if (p >= a.mPrime) {
      do {
        --next;
      } while (next > 1 && powers[next] == 0);
    }
    if (p > a.mPrime) {
      return intern(new Node(p, power, shift(a, powers, next)));
    } else {
      final Node[] children = new Node[a.mChildren.length];
      for (int i = 0; i < children.length; ++i) {
        if (a.mChildren[i] != null) {
          children[i] = shift(a.mChildren[i], powers, next);
        }
      }
      final int lo = a.mLow + (p == a.mPrime ? power : 0);
      result = lo == 0 && children.length == 1 ? children[0] : intern(new Node(a.mPrime, lo, children));
    }
    mScaled.put(a, result);
    return result;
  }

  private Node scale(final Node node, final int k, final int sign) {
    final int[] powers = new int[k + 1];
    int p = 1;
    for (int m = k; m > 1; m /= p) {
      p = Functions.LPF.i(m);
      powers[p] += sign;
    }
    mScaled.clear();
    return shift(node, powers, p);
  }

  protected boolean atOne() {
    return false;
  }

  @Override
  public Z next() {
    mNodes.clear();
    for (final Node node : mSets) {
      retain(node);
    }
    Z count = Z.ZERO;
    Node all = null;
    final Node[] next = new Node[mSets.length + 1];
    next[0] = mSets.length == 0 ? new Node(1, 0) : mSets[0];
    for (int k = 0; k < mSets.length; ++k) {
      if (k > 0) {
        next[k] = union(next[k], scale(mSets[k], k, -1));
      }
      mUnions.clear();
      next[k + 1] = scale(mSets[k], k + 1, 1);
    }
    mSets = next;
    for (int j = mSets.length - 1; j >= 0; --j) {
      final Node node = mSets[j];
      if (atOne()) {
        all = union(all, node);
        mUnions.clear();
      } else {
        count = count.add(node.size());
      }
    }
    return atOne() ? all.size() : count;
  }
}
