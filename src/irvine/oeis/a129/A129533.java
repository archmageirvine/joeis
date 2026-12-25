package irvine.oeis.a129;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A129533 Array read by antidiagonals: T(n,k) = binomial(n+1,2)*binomial(n+k,n+1) for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A129533 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A129533() {
    super(0, 0, 0, 1, (n, k) -> Functions.BINOMIAL.z(Z.valueOf(n).add(1), Z.TWO).multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(k), Z.valueOf(n).add(1))));
  }
}
