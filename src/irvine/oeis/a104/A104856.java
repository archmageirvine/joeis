package irvine.oeis.a104;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A104856 Triangle read by rows: T(n,k) = binomial(n,k)*binomial(k,floor(k/2))*binomial(n-k,floor((n-k)/2)) (0&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A104856 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A104856() {
    super(0, 0, 0, (n, k) -> Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(Functions.BINOMIAL.z(Z.valueOf(k), new Q(k, 2).floor())).multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(k), new Q(Z.valueOf(n).subtract(k), 2).floor())));
  }
}
