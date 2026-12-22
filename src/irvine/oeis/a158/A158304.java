package irvine.oeis.a158;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A158304 Numbers k such that k^2 contains no digit greater than 4.
 * @author Gregory Morse
 */
public class A158304 extends FilterSequence {

  /** Construct the sequence. */
  public A158304() {
    super(1, new LambdaSequence(0, Z::valueOf), n -> Functions.DIGIT_MAX.z(10, n.pow(2)).compareTo(Z.valueOf(5)) < 0);
  }
}
