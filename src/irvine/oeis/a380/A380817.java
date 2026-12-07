package irvine.oeis.a380;

import irvine.oeis.DirectSequence;
import irvine.oeis.a379.A379343;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A380817 a(n) = A379343(A380245(n)).
 * @author Gregory Morse
 */
public class A380817 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A380817() {
    super(1, DirectSequence.create(new A379343()), new A380245());
  }
}
