package irvine.oeis.a378;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A378931 Triangle read by rows, based on products of Jacobsthal numbers (A001045).
 * @author Gregory Morse
 */
public class A378931 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A378931() {
    super(1, 1, 1, (n, k) -> (Z.valueOf(k).equals(Z.valueOf(n)) ? new Q(Z.FOUR.pow(n).multiply(2).subtract(Z.valueOf(-2).pow(n)).subtract(1), 9) : new Q(Z.TWO).pow(Z.valueOf(n).subtract(1).subtract(k).longValueExact()).negate().multiply(Z.TWO.pow(Z.valueOf(k).add(1)).add(Z.NEG_ONE.pow(k)).square()).divide(9)).toZ());
  }
}
