package irvine.oeis.a002;

import irvine.oeis.a052.A052328;

/**
 * A002991 Number of n-node trees with a forbidden limb of length 5.
 * @author Sean A. Irvine
 */
public class A002991 extends A002988 {

  /** Construct the sequence. */
  public A002991() {
    super(new A052328());
  }
}
