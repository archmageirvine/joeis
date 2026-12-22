package irvine.oeis.a294;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A294652 Positive integers k such that the sum of decimal digits of (4^k - 1) equals 3*k.
 * @author Gregory Morse
 */
public class A294652 extends FilterSequence {

  /** Construct the sequence. */
  public A294652() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.multiply(3).equals(Functions.DIGIT_SUM.z(10, Z.valueOf(4).pow(n).subtract(1))));
  }
}
