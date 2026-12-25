package irvine.oeis.a124;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A124727 Triangle read by rows: T(n,k)=k*binomial(n-1,k-1)+binomial(n-1,k) (1&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A124727 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A124727() {
    super(1, 1, 1, (n, k) -> Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(k).subtract(1)).multiply(k).add(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(k))));
  }
}
