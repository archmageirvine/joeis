package irvine.oeis.a303;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A303588 Number of partitions of n that contain exactly two isolated singletons.
 * @author Gregory Morse
 */
public class A303588 extends LambdaSequence {

  /** Construct the sequence. */
  public A303588() {
    super(2, n -> n == 2 ? Z.ONE : Integers.SINGLETON.sum(3, (n + 2) / 2,
      j -> Functions.BELL.z(j - 1).multiply(Functions.BINOMIAL.z(n - j - 1, j - 3))));
  }
}
