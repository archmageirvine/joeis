package irvine.oeis.a375;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A375659 For 0&lt;=k&lt;=n, T(n,k) = the number of Dyck-type lattice paths of length n, starting at the point (0,k), triangle T read by rows.
 * @author Gregory Morse
 */
public class A375659 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A375659() {
    super(0, 0, 0, (n, k) ->
      Integers.SINGLETON.sum(0, k, i -> Functions.BINOMIAL.z(Z.valueOf(n), new Q(Z.valueOf(n).subtract(k),
        2).floor().add(i))));
  }
}
