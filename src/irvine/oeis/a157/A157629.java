package irvine.oeis.a157;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A157629 A general recursion triangle with third part a power triangle:m=2; Power triangle: f(n,k,m)=If[n*k*(n - k) == 0, 1, n^m - (k^m + (n - k)^m)]; Recursion: A(n,k,m)=(m*(n - k) + 1)*A(n - 1, k - 1, m) + (m*k + 1)*A(n - 1, k, m) + m*f(n, k, m)*A(n - 2, k - 1, m).
 * @author Gregory Morse
 */
public class A157629 extends Triangle {

  private final int mM;

  protected A157629(final int m) {
    mM = m;
  }

  /** Construct the sequence. */
  public A157629() {
    this(2);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0 || k == n) {
      return Z.ONE;
    }
    final Z f = Z.valueOf(n).pow(mM).subtract(Z.valueOf(k).pow(mM)).subtract(Z.valueOf(n - k).pow(mM));
    return get(n - 1, k - 1).multiply((long) mM * (n - k) + 1)
      .add(get(n - 1, k).multiply((long) mM * k + 1))
      .add(get(n - 2, k - 1).multiply(f).multiply(mM));
  }
}
