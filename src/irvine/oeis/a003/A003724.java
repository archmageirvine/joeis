package irvine.oeis.a003;

import irvine.oeis.gf.EgfSequence;

/**
 * A003724 Number of partitions of n-set into odd blocks.
 * @author Sean A. Irvine
 */
public class A003724 extends EgfSequence {

  /** Construct the sequence. */
  public A003724() {
    super(0, "exp(sinh(x))");
  }
}
