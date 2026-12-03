package irvine.oeis.a225;

import irvine.oeis.DirectSequence;
import irvine.oeis.a004.A004086;
import irvine.oeis.a055.A055017;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A225693 Alternating sum of digits of n.
 * @author Gregory Morse
 */
public class A225693 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A225693() {
    super(0, DirectSequence.create(new A055017()), new A004086());
  }
}
