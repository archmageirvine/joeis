package irvine.oeis.a173;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A173556 Triangle T(n,m) = (prime(n)-1)*(prime(m)- 1) mod 8 read by rows.
 * @author Gregory Morse
 */
public class A173556 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A173556() {
    super(1, 1, 1, (n, k) ->
      Functions.PRIME.z(n).subtract(1).multiply(Functions.PRIME.z(k).subtract(1)).mod(Z.EIGHT));
  }
}
