package irvine.oeis.a343;

import irvine.oeis.DirectSequence;
import irvine.oeis.a060.A060372;
import irvine.oeis.a289.A289831;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A343228 A binary encoding of the digits "+1" in balanced ternary representation of n.
 * @author Gregory Morse
 */
public class A343228 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A343228() {
    super(0, DirectSequence.create(new A289831()), new A060372());
  }
}
