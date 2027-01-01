package irvine.oeis.a398;

import irvine.oeis.gf.GfSequence;

/**
 * A398932 Main diagonal of the array T, where T(n,0) = A000032(n) (Lucas numbers) and T(n,k) = Sum_{m=0..n} T(m,k-1) for k &gt;= 1.
 * @author Sean A. Irvine
 */
public class A398932 extends GfSequence {

  /** Construct the sequence. */
  public A398932() {
    super(0, "(3+sqrt(1-4*x))*A108081(x)/2");
  }
}

