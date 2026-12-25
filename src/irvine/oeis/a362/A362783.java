package irvine.oeis.a362;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A362783 Square array A(n,k) = (n^(2*k + 1) + 1)/(n + 1), n &gt;= 0, k &gt;= 0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A362783 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A362783() {
    super(0, 0, 0, -1, (n, k) -> new Q(Z.valueOf(n).pow(Z.valueOf(2).multiply(k).add(1)).add(1), Z.valueOf(n).add(1)).toZ());
  }
}
