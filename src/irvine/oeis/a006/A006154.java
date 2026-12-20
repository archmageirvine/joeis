package irvine.oeis.a006;

import irvine.oeis.gf.EgfSequence;

/**
 * A006154 Number of labeled ordered partitions of an n-set into odd parts.
 * @author Sean A. Irvine
 */
public class A006154 extends EgfSequence {

  /** Construct the sequence. */
  public A006154() {
    super(0, "1/(1-sinh(x))");
  }
}
