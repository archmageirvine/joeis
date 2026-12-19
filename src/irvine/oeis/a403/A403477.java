package irvine.oeis.a403;

import irvine.oeis.FilterSequence;

/**
 * A403477 allocated for Robert Israel.
 * @author Sean A. Irvine
 */
public class A403477 extends FilterSequence {

  /** Construct the sequence. */
  public A403477() {
    super(1, new A403478(), PRIME);
  }
}
