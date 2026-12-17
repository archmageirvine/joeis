package irvine.oeis.a002;

import irvine.oeis.a052.A052321;

/**
 * A002989 Number of n-node trees with a forbidden limb of length 3.
 * @author Sean A. Irvine
 */
public class A002989 extends A002988 {

  /** Construct the sequence. */
  public A002989() {
    super(new A052321());
  }
}
