package irvine.oeis.a378;

import irvine.oeis.DifferenceSequence;

/**
 * A378034 First-differences of A378032 (greatest number &lt; prime(n) that is 1 or nonsquarefree).
 * @author Gregory Morse
 */
public class A378034 extends DifferenceSequence {

  /** Construct the sequence. */
  public A378034() {
    super(1, new A378032());
  }
}
