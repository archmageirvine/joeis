package irvine.oeis.a346;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.InducedBinaryWordSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A346307 Number of runs in the n-th word in A076478.
 * @author Gregory Morse
 */
public class A346307 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A346307() {
    super(1, new LambdaSequence(1, k -> Z.valueOf(k + 1)), InducedBinaryWordSequence::runs);
  }
}
