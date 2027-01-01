package irvine.oeis.a400;

import irvine.math.z.Z;
import irvine.oeis.TwoParameterFormSequence;

/**
 * A400389 Numbers of the form (3*x + 1)*(3*y + 1) with x, y &gt;= 1.
 * @author Sean A. Irvine
 */
public class A400389 extends TwoParameterFormSequence {

  /** Construct the sequence. */
  public A400389() {
    super(1, 1, 1, (x, y) -> x <= y ? Z.THREE.multiply(x).add(1).multiply(Z.THREE.multiply(y).add(1)) : null);
  }
}
