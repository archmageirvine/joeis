package irvine.oeis.a376;

import irvine.oeis.DirectSequence;
import irvine.oeis.a379.A379342;
import irvine.oeis.a379.A379343;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A376214 a(n) = A379342(A379343(n)).
 * @author Gregory Morse
 */
public class A376214 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A376214() {
    super(1, DirectSequence.create(new A379342()), new A379343());
  }
}
