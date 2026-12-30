package irvine.oeis.a263;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000290;
import irvine.oeis.a262.A262697;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A263088 a(n) = A262697(n^2).
 * @author Gregory Morse
 */
public class A263088 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A263088() {
    super(0, DirectSequence.create(new A262697()), new A000290());
  }
}
