package irvine.oeis.a006;

import irvine.oeis.gf.EgfSequence;

/**
 * A006505 Number of partitions of an n-set into boxes of size &gt;2.
 * @author Sean A. Irvine
 */
public class A006505 extends EgfSequence {

  /** Construct the sequence. */
  public A006505() {
    super(0, "exp(exp(x)-1-x-x^2/2)");
  }
}
