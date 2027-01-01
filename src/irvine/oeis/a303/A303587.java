package irvine.oeis.a303;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A303587 Number of partitions of n that contain exactly one isolated singleton.
 * @author Gregory Morse
 */
public class A303587 extends LambdaSequence {

  /** Construct the sequence. */
  public A303587() {
    super(0, n -> n == 1 ? Z.ONE : Integers.SINGLETON.sum(2, (n + 1) / 2,
      j -> Functions.BELL.z(j - 1).multiply(Functions.BINOMIAL.z(n - j - 1, j - 2))));
  }
}
