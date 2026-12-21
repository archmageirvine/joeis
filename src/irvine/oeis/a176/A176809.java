package irvine.oeis.a176;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A176809 Triangle read by rows: T(n,m) = 1 - (ceiling((n-1)/m) + ceiling((n-1)/(n-m+1))) + ceiling((n-1)/1) + ceiling((n-1)/(n-1+1)).
 * @author Gregory Morse
 */
public class A176809 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A176809() {
    super(1, 1, 1, (n, k) ->
      Z.ONE.subtract(new Q(Z.valueOf(n).subtract(1), k).ceiling().add(new Q(Z.valueOf(n).subtract(1),
        Z.valueOf(n).subtract(k).add(1)).ceiling())).add(new Q(Z.valueOf(n).subtract(1), 1).ceiling())
        .add(new Q(Z.valueOf(n).subtract(1), Z.valueOf(n).subtract(1).add(1)).ceiling()));
  }
}
