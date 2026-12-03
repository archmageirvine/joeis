package irvine.oeis.a382;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a178.A178707;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A382667 Position of the first instance of prime(n), in base 2, in the binary representation of Pi after the binary point.
 * @author Gregory Morse
 */
public class A382667 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A382667() {
    super(1, DirectSequence.create(new A178707()), new A000040());
  }
}
