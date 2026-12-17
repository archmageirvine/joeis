package irvine.oeis.a002;

import irvine.oeis.a052.A052329;

/**
 * A002992 Number of n-node trees with a forbidden limb of length 6.
 * @author Sean A. Irvine
 */
public class A002992 extends A002988 {

  /** Construct the sequence. */
  public A002992() {
    super(new A052329());
  }
}
