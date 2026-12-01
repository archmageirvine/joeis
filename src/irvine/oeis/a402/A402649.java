package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.TwoParameterFormSequence;

/**
 * A402649 Numbers of the form 3*x*y - x - y with x, y &gt;= 1.
 * @author Sean A. Irvine
 */
public class A402649 extends TwoParameterFormSequence {

  /** Construct the sequence. */
  public A402649() {
    super(1, 1, 1, (x, y) -> x <= y ? Z.valueOf(3 * x).multiply(y).subtract(x + y) : null);
  }
}
