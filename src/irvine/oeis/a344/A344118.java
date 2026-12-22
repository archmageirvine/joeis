package irvine.oeis.a344;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A344118 Triangle of numbers T(n,k) = floor((A089072(n,k)-A019538(n,k))/A019538(n,k)) read by rows, n&gt;=1, 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A344118 extends LambdaTable {

  /** Construct the sequence. */
  public A344118() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) ->
      new Q(Z.valueOf(k).pow(n).subtract(Functions.FACTORIAL.z(k)
        .multiply(Functions.STIRLING2.z(Z.valueOf(n), Z.valueOf(k)))), Functions.FACTORIAL.z(k)
        .multiply(Functions.STIRLING2.z(Z.valueOf(n), Z.valueOf(k)))).floor());
  }
}
