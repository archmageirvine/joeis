package irvine.oeis.a378;

import irvine.oeis.DifferenceSequence;

/**
 * A378036 First differences of A378033 (greatest positive integer &lt; n that is 1 or nonsquarefree).
 * @author Gregory Morse
 */
public class A378036 extends DifferenceSequence {

  /** Construct the sequence. */
  public A378036() {
    super(1, new A378033());
  }
}
