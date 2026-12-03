package irvine.oeis.a260;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000142;
import irvine.oeis.a000.A000149;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A260229 a(n) = floor(e^(n!)).
 * @author Gregory Morse
 */
public class A260229 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A260229() {
    super(1, DirectSequence.create(new A000149()), new A000142());
  }
}
