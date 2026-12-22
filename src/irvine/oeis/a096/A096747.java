package irvine.oeis.a096;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A096747 Triangle read by rows: T(n,1) = 1, T(n,k) = T(n-1,k)+(n-1)*T(n-1,k-1) for 1&lt;=k&lt;=n+1.
 * @author Gregory Morse
 */
public class A096747 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A096747() {
    super(0, 0, 0, (n, k) ->
      Integers.SINGLETON.sum(0, k, i -> Functions.STIRLING1.z(Z.valueOf(n), Z.valueOf(n)
        .subtract(i)).abs()));
  }
}
