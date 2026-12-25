package irvine.oeis.a355;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A355474 Square array T(m,n) = Card({ (i, j) : 1 &lt;= i &lt;= m, 1 &lt;= j &lt;= min(n, i), GCD(i, j) = 1 }), read by antidiagonals upwards.
 * @author Gregory Morse
 */
public class A355474 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A355474() {
    super(1, 1, 1, 1, (m, n) -> Integers.SINGLETON.sum(1, m, i -> Integers.SINGLETON.sum(1, Z.valueOf(n).min(Z.valueOf(i)).longValueExact(), j -> Functions.GCD.z(Z.valueOf(i), Z.valueOf(j)).equals(Z.ONE) ? Z.ONE : Z.ZERO)));
  }
}
