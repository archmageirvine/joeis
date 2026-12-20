package irvine.oeis.a000;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A000198 Largest order of automorphism group of a tournament with n nodes.
 * @author Sean A. Irvine
 */
public class A000198 extends CachedSequence {

  // After Alois P. Heinz


  private int ilog3(final int n) {
    long m = n;
    int l = 0;
    while (m >= 3) {
      ++l;
      m /= 3;
    }
    return l;
  }

  /** Construct the sequence. */
  public A000198() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    final int nl = ilog3(n);
    if (Z.THREE.pow(nl).longValueExact() == n) {
      return Z.THREE.pow(Z.THREE.pow(ilog3(n)).subtract(1).divide2().intValueExact());
    }
    int t;
    if (n % 5 == 0 && (t = Z.THREE.pow(ilog3(n / 5)).intValueExact()) == n / 5) {
      return Z.THREE.pow((t * 5 - 5) / 2).multiply(5);
    }
    if (n % 7 == 0 && (t = Z.THREE.pow(ilog3(n / 7)).intValueExact()) == n / 7) {
      return Z.THREE.pow((t * 7 - 5) / 2).multiply(7);
    }
    if (n % 3 == 0) {
      return Z.THREE.pow(n / 3).multiply(a(n / 3));
    }
    t = n % 9;
    if (t == 1 || t == 2 || t == 4) {
      return a(n - 1);
    }
    if (t == 8) {
      return a(n - 1).max(a(5).multiply(a(n - 5)));
    }
    if (t == 5) {
      return a(2).multiply(a(n - 2)).max(a(5).multiply(a(n - 5))).max(a(7).multiply(a(n - 7)));
    }
    return a(7).multiply(a(n - 7));
  }
}
