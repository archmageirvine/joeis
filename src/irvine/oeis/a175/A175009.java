package irvine.oeis.a175;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A175009 Triangle read by rows, antidiagonals of an array formed from variants of A001318, generalized pentagonal numbers.
 * @author Gregory Morse
 */
public class A175009 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A175009() {
    super(1, 1, 1, (n, k) -> Z.valueOf(n).subtract(k).add(1).multiply(Functions.BINOMIAL.z(Z.valueOf(k).add(1), Z.TWO).subtract(1).subtract(Functions.BINOMIAL.z(new Q(k, 2).floor().add(1), Z.TWO))).add(1));
  }
}
