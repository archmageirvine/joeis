package irvine.oeis.a402;

import irvine.math.cr.CR;

/**
 * A402071 allocated for Clark Kimberling.
 * @author Sean A. Irvine
 */
public class A402071 extends A402065 {

  /** Construct the sequence. */
  public A402071() {
    super(CR.THREE.subtract(CR.SQRT2));
  }
}
