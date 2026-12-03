package irvine.oeis.a139;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000005;
import irvine.oeis.a061.A061799;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A139770 Smallest number having at least as many divisors as n.
 * @author Gregory Morse
 */
public class A139770 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A139770() {
    super(1, DirectSequence.forceCreate(1, new A061799()), new A000005());
  }
}
