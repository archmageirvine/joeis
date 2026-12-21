package irvine.oeis.a110;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A110770 Triangle read by rows: T(n,k) = binomial(t(n) - t(k-1),k), where t(j) = j*(j+1)/2; 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A110770 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A110770() {
    super(1, 1, 1, (n, k) ->
      Functions.BINOMIAL.z(Functions.BINOMIAL.z(Z.valueOf(n).add(1), Z.TWO)
        .subtract(Functions.BINOMIAL.z(Z.valueOf(k), Z.TWO)), Z.valueOf(k)));
  }
}
