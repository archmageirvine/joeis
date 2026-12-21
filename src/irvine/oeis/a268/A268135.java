package irvine.oeis.a268;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A268135 Numbers n such that the digit sum of n^2 is a divisor of the digit sum of n.
 * @author Gregory Morse
 */
public class A268135 extends FilterSequence {

  /** Construct the sequence. */
  public A268135() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.DIGIT_SUM.z(10, n).mod(Functions.DIGIT_SUM.z(10, n.pow(2))).equals(Z.valueOf(0)));
  }
}
