package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.TwoParameterFormSequence;

/**
 * A402647 Numbers of the form (3*x - 1)*(3*y - 1) with x, y &gt;= 1.
 * @author Sean A. Irvine
 */
public class A402647 extends TwoParameterFormSequence {

  /** Construct the sequence. */
  public A402647() {
    super(1, 1, 1, (x, y) -> x <= y ? Z.valueOf(3 * x - 1).multiply(3 * y - 1) : null);
  }
}
