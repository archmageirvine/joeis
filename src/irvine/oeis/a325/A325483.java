package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A325483 Numbers whose sum of their decimal digits is less than or equal to the sum of the digits of their binary representation.
 * @author Gregory Morse
 */
public class A325483 extends FilterSequence {

  /** Construct the sequence. */
  public A325483() {
    super(1, new LambdaSequence(0, Z::valueOf), n -> Functions.DIGIT_SUM.z(10, n).compareTo(Functions.DIGIT_SUM.z(2, n)) <= 0);
  }
}
