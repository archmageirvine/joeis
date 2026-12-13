package irvine.oeis.a388;

import irvine.oeis.EulerCandidateRank;
import irvine.oeis.a386.A386428;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A388279 Positions of powerful terms among the numbers satisfying Euler's condition for odd perfect numbers (A228058).
 * @author Gregory Morse
 */
public class A388279 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A388279() {
    super(1, new A386428(), new EulerCandidateRank()::count);
  }
}
