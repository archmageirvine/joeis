package irvine.oeis.a332;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A332104 Triangle read by rows in which row n &gt;= 0 lists numbers from 0 to n starting at floor(n/2) and using alternatively larger respectively smaller numbers than the values used so far.
 * @author Gregory Morse
 */
public class A332104 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A332104() {
    super(0, 0, 0, (n, k) -> new Q(Z.NEG_ONE.pow(Z.valueOf(n).subtract(k)).multiply(k).add(n), 2).floor());
  }
}
