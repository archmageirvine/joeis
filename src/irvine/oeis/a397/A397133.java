package irvine.oeis.a397;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A397133 Triangle T(n,m) read by rows: the number of partitions of [1..n] into sets of size m.
 * @author Gregory Morse
 */
public class A397133 extends LambdaTriangle {

  /** Construct the sequence. */
  public A397133() {
    super(1, 1, 1, (n, k) -> n % k != 0 ? Z.ZERO : Functions.FACTORIAL.z(n).divide(Functions.FACTORIAL.z(k).pow(n / k)).divide(Functions.FACTORIAL.z(n / k)));
  }
}
