package irvine.oeis.a175;

import irvine.math.z.Z;
import irvine.oeis.a001.A001097;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A175510 (2*n)-th twin prime minus 2*(n-th twin prime).
 * @author Gregory Morse
 */
public class A175510 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A175510() {
    super(1, (n, s) -> s[0].a(2 * n).subtract(Z.valueOf(2).multiply(s[0].a(n))),
      source(1, new A001097()));
  }
}
