package irvine.oeis.a331;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000265;
import irvine.oeis.a241.A241909;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A331732 Odd part of A241909(n).
 * @author Gregory Morse
 */
public class A331732 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A331732() {
    super(1, DirectSequence.create(new A000265()), new A241909());
  }
}
