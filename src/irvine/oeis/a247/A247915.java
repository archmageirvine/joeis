package irvine.oeis.a247;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;

/**
 * A247915 Numbers k such that A247914(k+1) = A247914(k) + 1.
 * @author Gregory Morse
 */
public class A247915 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A247915() {
    super(1, 1, new DifferenceSequence(new A247914()), 1);
  }
}
