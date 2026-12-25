package irvine.oeis.a368;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A368479 Square array T(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where T(n,k) = Sum_{j=0..n} 2^j * j^k.
 * @author Gregory Morse
 */
public class A368479 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A368479() {
    super(0, 0, 0, -1, (n, k) -> Integers.SINGLETON.sum(0, n, j -> Z.ONE.shiftLeft(j).multiply(Z.valueOf(j).pow(k))));
  }
}
