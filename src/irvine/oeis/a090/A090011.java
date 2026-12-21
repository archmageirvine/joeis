package irvine.oeis.a090;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A090011 T(n,k) = number of partitions of binomial(n,k), 0&lt;=k&lt;=n, triangular array read by rows.
 * @author Gregory Morse
 */
public class A090011 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A090011() {
    super(0, 0, 0, (n, k) -> Functions.PARTITIONS.z(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))));
  }
}
