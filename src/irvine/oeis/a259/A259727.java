package irvine.oeis.a259;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A259727 Sum of digits of a(n) equals the sum of digits of 3*a(n).
 * @author Gregory Morse
 */
public class A259727 extends FilterSequence {

  /** Construct the sequence. */
  public A259727() {
    super(1, new LambdaSequence(0, Z::valueOf), n -> Functions.DIGIT_SUM.z(10, n).equals(Functions.DIGIT_SUM.z(10, n.multiply(3))));
  }
}
