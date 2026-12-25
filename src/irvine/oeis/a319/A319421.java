package irvine.oeis.a319;

import irvine.oeis.base.BinaryWordResistance;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A319421 Triangle read by rows: T(n,k) (1 &lt;= k &lt;= n) = one-half of the number of binary vectors of length n and cuts-resistance k.
 * @author Gregory Morse
 */
public class A319421 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A319421() {
    super(1, 1, 1, (n, k) -> BinaryWordResistance.cutsCount(n, k, true));
  }
}
