package irvine.oeis.a258;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.closure.DistinctMultiplicativeClosureSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A258116 The Heinz numbers in increasing order of the partitions into distinct odd parts.
 * @author Gregory Morse
 */
public class A258116 extends DistinctMultiplicativeClosureSequence {

  /** Construct the sequence. */
  public A258116() {
    super(1, new SimpleTransformSequence(new LambdaSequence(0, n -> Z.valueOf(2 * n + 1)), Functions.PRIME::z));
  }
}
