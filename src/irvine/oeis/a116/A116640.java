package irvine.oeis.a116;

import irvine.oeis.DirectSequence;
import irvine.oeis.a059.A059893;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A116640 a(n) = A116623(A059893(n)).
 * @author Gregory Morse
 */
public class A116640 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A116640() {
    super(0, DirectSequence.create(new A116623()), new A059893(), null, 1);
  }
}
