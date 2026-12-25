package irvine.oeis.a396;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A396583 Triangle read by rows: T(n, k) = binomial(n, k) * A396201(k).
 * @author Gregory Morse
 */
public class A396583 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A396583() {
    super(0, 0, 0, (n, k) -> Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(Z.NEG_ONE.pow(Z.valueOf(k).add(1))).multiply(Functions.FIBONACCI.z(Z.valueOf(k).subtract(2)).multiply(2).add(Functions.FIBONACCI.z(Z.valueOf(k).add(1)))));
  }
}
