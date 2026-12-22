package irvine.oeis.a335;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A335997 Triangle read by rows: T(n,k) = Product_{i=n-k+1..n} i! for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A335997 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A335997() {
    super(0, 0, 0, (n, k) ->
      Integers.SINGLETON.product(Z.valueOf(n).subtract(k).add(1).longValueExact(), n,
        i -> Functions.FACTORIAL.z(i)));
  }
}
