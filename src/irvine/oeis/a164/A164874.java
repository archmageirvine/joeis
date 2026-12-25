package irvine.oeis.a164;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A164874 Triangle read by rows: T(1,1)=2; T(n,k)=2*T(n-1,k)+1, 1&lt;=k&lt;n; T(n,n)=2*(T(n-1,n-1)+1).
 * @author Gregory Morse
 */
public class A164874 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A164874() {
    super(1, 1, 1, (n, k) -> new Q(Z.valueOf(2).pow(Z.valueOf(n).add(1))).subtract(new Q(Z.valueOf(2)).pow(Z.valueOf(n).subtract(k).longValueExact())).subtract(1).toZ());
  }
}
