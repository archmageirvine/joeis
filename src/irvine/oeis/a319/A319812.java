package irvine.oeis.a319;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A319812 Square array read by antidiagonals: T(n,k) = (1 + i)-adic valuation of n + k*i, n &gt;= 0, k &gt;= 0, or -1 if n + k*i = 0.
 * @author Gregory Morse
 */
public class A319812 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A319812() {
    super(0, 0, 0, -1, (n, k) -> Z.valueOf(Z.valueOf(n).square().add(Z.valueOf(k).square()).getLowestSetBit()));
  }
}
