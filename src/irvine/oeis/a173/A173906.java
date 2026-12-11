package irvine.oeis.a173;

import irvine.math.z.Z;
import irvine.oeis.a062.A062940;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A173906 Total number of digits of the squares of all n-digit numbers.
 * @author Gregory Morse
 */
public class A173906 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A173906() {
    super(1, (n, s) -> Z.valueOf(2).multiply(Z.valueOf(n)).subtract(1).multiply(s[0].a(2 * n - 1)).add(Z.valueOf(2).multiply(Z.valueOf(n)).multiply(s[0].a(2 * n))),
      source(1, new A062940()));
  }
}
