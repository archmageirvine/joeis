package irvine.oeis.a298;

import irvine.oeis.DirectSequence;
import irvine.oeis.a056.A056240;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A298615 Let b(k) be A056240(k); this sequence lists numbers b(2n) such that there is at least one m &gt; n for which b(2m) &lt; b(2n) belongs to A297150.
 * @author Gregory Morse
 */
public class A298615 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A298615() {
    super(1, DirectSequence.create(new A056240()), new A298366());
  }
}
