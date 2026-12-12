package irvine.oeis.a119;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a086.A086793;

/**
 * A119396 Numbers n such that A086793(n)=20.
 * @author Gregory Morse
 */
public class A119396 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A119396() {
    super(1, 1, new A086793(), 20L);
  }
}
