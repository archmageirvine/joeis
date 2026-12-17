package irvine.oeis.a002;

import irvine.oeis.a052.A052327;

/**
 * A002990 Number of n-node trees with a forbidden limb of length 4.
 * @author Sean A. Irvine
 */
public class A002990 extends A002988 {

  /** Construct the sequence. */
  public A002990() {
    super(new A052327());
  }
}
