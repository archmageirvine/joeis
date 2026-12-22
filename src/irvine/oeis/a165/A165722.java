package irvine.oeis.a165;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A165722 Positive integers k such that the sum of decimal digits of (16^k - 1) equals 6*k.
 * @author Gregory Morse
 */
public class A165722 extends FilterSequence {

  /** Construct the sequence. */
  public A165722() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.multiply(6).equals(Functions.DIGIT_SUM.z(10, Z.valueOf(16).pow(n).subtract(1))));
  }
}
