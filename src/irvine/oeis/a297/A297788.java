package irvine.oeis.a297;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.ConvolutionSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LimitedPartCountPartitions;

/**
 * A297788 Number of partitions of n into 3 squares and a nonnegative cube.
 * @author Gregory Morse
 */
public class A297788 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A297788() {
    super(0, new LimitedPartCountPartitions(0, 0, 3, Predicates.SQUARE::is, false),
      new LambdaSequence(0, n -> n >= 0 && Predicates.CUBE.is(n) ? Z.ONE : Z.ZERO));
  }
}
