package irvine.oeis.a375;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a374.A374966;

/**
 * A375060 Values of k for which A374966(k) = 0.
 * @author Gregory Morse
 */
public class A375060 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A375060() {
    super(1, 0, new A374966(), 0);
  }
}
