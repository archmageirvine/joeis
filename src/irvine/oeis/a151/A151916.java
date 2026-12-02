package irvine.oeis.a151;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a108.A108197;

/**
 * A151916 Numbers n such that A108197(n) = 0.
 * @author Gregory Morse
 */
public class A151916 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A151916() {
    super(1, 1, new A108197(), 0);
  }
}
