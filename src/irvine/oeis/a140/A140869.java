package irvine.oeis.a140;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A140869 Triangle read by rows where T(m,n) = floor((2mn+m+n-2)/2), m &gt;= n &gt;= 1.
 * @author Gregory Morse
 */
public class A140869 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A140869() {
    super(1, 1, 1, (n, m) -> new Q(Z.TWO.multiply(n).multiply(m).add(m).add(n).subtract(2), 2).floor());
  }
}
