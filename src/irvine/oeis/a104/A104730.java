package irvine.oeis.a104;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A104730 Triangle read by rows: T(n,k)=C(n+1,k)-C(k,n-k+1).
 * @author Gregory Morse
 */
public class A104730 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A104730() {
    super(1, 0, 0, (n, k) ->
      Functions.BINOMIAL.z(Z.valueOf(n).add(1), Z.valueOf(k)).subtract(Functions.BINOMIAL.z(Z.valueOf(k),
        Z.valueOf(n).subtract(k).add(1))));
  }
}
