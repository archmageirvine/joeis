package irvine.oeis.a259;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A259489 Numbers n such that n plus the cube of sum of digits of n is a perfect square.
 * @author Gregory Morse
 */
public class A259489 extends FilterSequence {

  /** Construct the sequence. */
  public A259489() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.DIGIT_SUM.z(10, n).pow(3).add(n).isSquare());
  }
}
