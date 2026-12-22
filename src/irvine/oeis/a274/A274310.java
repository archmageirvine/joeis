package irvine.oeis.a274;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A274310 Triangle read by rows: T(n,k) = number of parity alternating partitions of [n] into k blocks (1 &lt;= k &lt;= m).
 * @author Gregory Morse
 */
public class A274310 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A274310() {
    super(1, 1, 1, (n, k) ->
      Integers.SINGLETON.sum(0, Z.valueOf(k).subtract(1).longValueExact(),
        i -> Functions.STIRLING2.z(new Q(Z.valueOf(n).add(2), 2).floor(), Z.valueOf(i).add(1))
        .multiply(Functions.STIRLING2.z(new Q(Z.valueOf(n).add(1), 2).floor(), Z.valueOf(k)
        .subtract(i)))));
  }
}
