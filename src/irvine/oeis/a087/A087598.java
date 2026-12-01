package irvine.oeis.a087;

import irvine.oeis.FiniteSequence;

/**
 * A087598 Numbers m such that all terms in the sequence m, A040115(m), A040115(A040115(m)), ..., 0 are triangular numbers (A000217).
 * @author Sean A. Irvine
 */
public class A087598 extends FiniteSequence {

  /** Construct the sequence. */
  public A087598() {
    super(1, FINITE, 0, 1, 3, 6, 10, 21, 28, 36, 45, 55, 66, 78, 171, 465, 528, 666, 2211, 4465, 22791, 333336);
  }
}
