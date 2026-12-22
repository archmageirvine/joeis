package irvine.oeis.a173;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A173639 Numbers n such that the sum of the digits of 11*n is odd.
 * @author Gregory Morse
 */
public class A173639 extends FilterSequence {

  /** Construct the sequence. */
  public A173639() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.DIGIT_SUM.z(10, n.multiply(11)).isOdd());
  }
}
