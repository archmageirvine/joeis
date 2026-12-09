package irvine.oeis.a356;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a253.A253553;
import irvine.oeis.triangle.LambdaArray;

/**
 * A356300 Square array read by antidiagonals. A(n,k) is the nearest common ancestor of n and k in the binary tree depicted in A253563.
 * depicted in A253563.
 * @author Gregory Morse
 */
public class A356300 extends LambdaArray {

  /** Construct the sequence. */
  public A356300() {
    this(new CachedSequence(1, new A253553()::a));
  }

  private final CachedSequence mParent;

  private A356300(final CachedSequence parent) {
    super(1, 1, 1, -1, (n, k) -> ancestor(parent, Z.valueOf(n), Z.valueOf(k)));
    mParent = parent;
  }

  /**
   * Return the nearest common ancestor of two positive labels.
   * @param n first label
   * @param k second label
   * @return the common ancestor
   */
  public Z ancestor(final Z n, final Z k) {
    return ancestor(mParent, n, k);
  }

  private static Z ancestor(final CachedSequence parent, final Z n, final Z k) {
    Z a = n;
    Z b = k;
    // Each parent is strictly smaller, so advance the larger label first.
    while (!a.equals(b)) {
      if (a.compareTo(b) > 0) {
        a = parent.a(a);
      } else {
        b = parent.a(b);
      }
    }
    return a;
  }
}
