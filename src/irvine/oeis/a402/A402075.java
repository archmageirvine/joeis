package irvine.oeis.a402;

import irvine.math.cr.CR;

/**
 * A402075 allocated for Clark Kimberling.
 * @author Sean A. Irvine
 */
public class A402075 extends A402065 {

  /** Construct the sequence. */
  public A402075() {
    super(CR.FIVE.sqrt().add(1));
  }
}
