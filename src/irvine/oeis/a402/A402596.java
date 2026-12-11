package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.a319.A319710;
import irvine.oeis.a359.A359550;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A402596 a(n) = 1 if n has no p^p-factors and its least prime factor appears with multiplicity 1, otherwise 0.
 * @author Gregory Morse
 */
public class A402596 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A402596() {
    super(1, (n, s) -> n == 1 ? Z.ZERO : s[1].a(n).multiply(Z.ONE.subtract(s[0].a(n))),
      source(1, new A319710()), source(0, new A359550()));
  }
}
