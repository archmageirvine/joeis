package irvine.oeis.a115;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A115718 Inverse of number triangle A115717; a divide-and-conquer related triangle.
 * @author Gregory Morse
 */
public class A115718 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A115718() {
    super(0, 0, 0, (n, k) ->
      Z.valueOf(n).isOdd() ? ((Z.valueOf(k)
        .compareTo(Z.valueOf(n)) < 0) ? Z.ZERO : Z.ONE) : ((new Q(Z.valueOf(k)).compareTo(new Q(n,
        2)) < 0) ? Z.valueOf(-3) : Z.ONE));
  }
}
