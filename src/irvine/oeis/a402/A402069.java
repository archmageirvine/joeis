package irvine.oeis.a402;

import irvine.math.cr.CR;

/**
 * A402069 allocated for Clark Kimberling.
 * @author Sean A. Irvine
 */
public class A402069 extends A402065 {

  /** Construct the sequence. */
  public A402069() {
    super(CR.THREE.sqrt().add(2));
  }
}
