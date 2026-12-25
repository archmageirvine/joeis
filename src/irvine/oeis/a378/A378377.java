package irvine.oeis.a378;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A378377 Triangle read by rows: T(n,k) is the number of non-descending sequences with length k such that the maximum of the length and the last number is n.
 * @author Gregory Morse
 */
public class A378377 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A378377() {
    super(1, 1, 1, (n, k) -> Z.valueOf(k).compareTo(Z.valueOf(n)) < 0 ? Functions.BINOMIAL.z(Z.valueOf(k).add(n).subtract(2), Z.valueOf(n).subtract(1)) : Functions.BINOMIAL.z(Z.TWO.multiply(n).subtract(1), Z.valueOf(n)));
  }
}
