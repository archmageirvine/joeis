package irvine.oeis.a005;

import irvine.math.z.Z;

/**
 * A005524 Values k arising from a construction of Hirschfeld of k-arcs on elliptic curves over GF(q), where q = A246655(n) is the n-th prime power &gt; 1.
 * @author Gregory Morse
 */
public class A005524 extends A005523 {

  @Override
  public Z a(final long n) {
    return super.a(n).divide2();
  }

  @Override
  public Z next() {
    return super.next().divide2();
  }
}
