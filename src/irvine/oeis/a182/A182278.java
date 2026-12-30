package irvine.oeis.a182;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a068.A068869;

/**
 * A182278 Indices n such that A068869(n)&lt;A068869(n-1).
 * @author Gregory Morse
 */
public class A182278 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A182278() {
    super(1, 2, new DifferenceSequence(new A068869()), k -> k.signum() < 0);
  }
}
