package irvine.oeis.a283;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A283424 Number T(n,k) of blocks of size &gt;= k in all set partitions of [n], assuming that every set partition contains one block of size zero; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A283424 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A283424() {
    super(0, 0, 0, (n, k) ->
      Integers.SINGLETON.sum(0, Z.valueOf(n).subtract(k).longValueExact(),
        j -> Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(j)).multiply(Functions.BELL.z(j))));
  }
}
