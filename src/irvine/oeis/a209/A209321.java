package irvine.oeis.a209;

import irvine.oeis.FilterPositionSequence;

/**
 * A209321 Indices k for which A209312(k) = 2.
 * @author Gregory Morse
 */
public class A209321 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A209321() {
    super(1, 1, new A209312(), 2);
  }
}
