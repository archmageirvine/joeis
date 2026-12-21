package irvine.oeis.a136;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A136791 Triangle read by rows: T(n,k) = 2 * A011971(n,k) - 1.
 * @author Gregory Morse
 */
public class A136791 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A136791() {
    super(0, 0, 0, (n, k) ->
      Integers.SINGLETON.sum(0, k, i -> Functions.BINOMIAL.z(Z.valueOf(k), Z.valueOf(i))
        .multiply(Functions.BELL.z(Z.valueOf(n).subtract(k).add(i)))).multiply(2).subtract(1));
  }
}
