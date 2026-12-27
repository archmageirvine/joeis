package irvine.oeis.a260;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A260702 Numbers n such that 3*n and n^2 have the same digit sum.
 * @author Gregory Morse
 */
public class A260702 extends FilterSequence {

  /** Construct the sequence. */
  public A260702() {
    super(1, new LambdaSequence(0, Z::valueOf), n ->
      Functions.DIGIT_SUM.z(10, n.multiply(3)).equals(Functions.DIGIT_SUM.z(10, n.square())));
  }
}
