package irvine.oeis.a341;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.closure.MultiplicativeClosureSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A341449 Heinz numbers of integer partitions into odd parts &gt; 1.
 * @author Gregory Morse
 */
public class A341449 extends MultiplicativeClosureSequence {

  /** Construct the sequence. */
  public A341449() {
    super(1, new SimpleTransformSequence(new LambdaSequence(1, n -> Z.valueOf(2 * n + 1)), Functions.PRIME::z));
  }
}
