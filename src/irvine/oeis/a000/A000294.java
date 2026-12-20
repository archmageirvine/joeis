package irvine.oeis.a000;

import irvine.oeis.transform.EulerTransform;

/**
 * A000294 Expansion of g.f. Product_{k &gt;= 1} (1 - x^k)^(-k*(k+1)/2).
 * @author Sean A. Irvine
 */
public class A000294 extends EulerTransform {

  /** Construct the sequence. */
  public A000294() {
    super(0, new A000217().skip(1), 1);
  }
}
