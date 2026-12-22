package irvine.oeis.a241;

import irvine.oeis.InverseSequence;
import irvine.oeis.a240.A240808;

/**
 * A241218 Smallest number m such that A240808(m) = n.
 * @author Gregory Morse
 */
public class A241218 extends InverseSequence {

  /** Construct the sequence. */
  public A241218() {
    super(0, 0, new A240808(), 0);
  }
}
