package irvine.oeis.a380;

import irvine.oeis.DirectSequence;
import irvine.oeis.a379.A379343;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A380200 a(n) = A379343(A379343(n)).
 * @author Gregory Morse
 */
public class A380200 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A380200() {
    super(1, DirectSequence.create(new A379343()), new A379343());
  }
}
