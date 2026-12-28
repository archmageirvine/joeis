package irvine.oeis.a379;

import irvine.oeis.transform.MobiusTransformSequence;

/**
 * A379218 M\u00f6bius transform of A379108.
 * @author Gregory Morse
 */
public class A379218 extends MobiusTransformSequence {

  /** Construct the sequence. */
  public A379218() {
    super(1, new A379108(), 0);
    super.next();
  }
}
