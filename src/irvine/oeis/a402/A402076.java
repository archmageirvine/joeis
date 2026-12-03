package irvine.oeis.a402;

import irvine.math.cr.CR;

/**
 * A402076 allocated for Clark Kimberling.
 * @author Sean A. Irvine
 */
public class A402076 extends A402065 {

  /** Construct the sequence. */
  public A402076() {
    super(CR.FIVE.sqrt().divide(2).add(1));
  }
}
