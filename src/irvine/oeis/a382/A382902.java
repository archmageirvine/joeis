package irvine.oeis.a382;

import irvine.oeis.DirectSequence;
import irvine.oeis.a007.A007948;
import irvine.oeis.a046.A046100;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A382902 The largest cubefree divisor of the n-th biquadratefree number.
 * @author Gregory Morse
 */
public class A382902 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A382902() {
    super(1, DirectSequence.create(new A007948()), new A046100());
  }
}
