package irvine.oeis.a266;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A266315 Numbers n such that 2*n and n^3 have the same digit sum.
 * @author Gregory Morse
 */
public class A266315 extends FilterSequence {

  /** Construct the sequence. */
  public A266315() {
    super(1, new LambdaSequence(0, Z::valueOf), n ->
      Functions.DIGIT_SUM.z(10, n.multiply(2)).equals(Functions.DIGIT_SUM.z(10, n.pow(3))));
  }
}
