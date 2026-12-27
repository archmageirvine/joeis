package irvine.oeis.a276;

import irvine.oeis.a084.A084708;
import irvine.oeis.transform.MobiusTransformSequence;

/**
 * A276548 Number of primitive (period n) bracelet structures using an infinite alphabet.
 * @author Gregory Morse
 */
public class A276548 extends MobiusTransformSequence {

  /** Construct the sequence. */
  public A276548() {
    super(1, new A084708(), 0);
    super.next(); // Omit the transform placeholder at n=0.
  }
}
