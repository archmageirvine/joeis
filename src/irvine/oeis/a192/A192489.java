package irvine.oeis.a192;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a099.A099427;

/**
 * A192489 Numbers m such that A099427(m) = 2.
 * @author Gregory Morse
 */
public class A192489 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A192489() {
    super(1, 1, new A099427(), 2);
  }
}
