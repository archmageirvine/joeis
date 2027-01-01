package irvine.oeis.a175;

import irvine.oeis.FilterPositionSequence;

/**
 * A175817 Places n such that A175816(n) = 0.
 * @author Gregory Morse
 */
public class A175817 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A175817() {
    super(1, 1, new A175816(), 0);
  }
}
