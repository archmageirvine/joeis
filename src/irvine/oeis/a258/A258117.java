package irvine.oeis.a258;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.closure.DistinctMultiplicativeClosureSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A258117 The Heinz numbers in increasing order of the partitions into distinct even parts.
 * @author Gregory Morse
 */
public class A258117 extends DistinctMultiplicativeClosureSequence {

  /** Construct the sequence. */
  public A258117() {
    super(1, new SimpleTransformSequence(new LambdaSequence(1, n -> Z.valueOf(2 * n)), Functions.PRIME::z));
  }
}
