package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A176760 Numbers k such that k^2 and k^4 have the same sum of digits.
 * @author Gregory Morse
 */
public class A176760 extends FilterSequence {

  /** Construct the sequence. */
  public A176760() {
    super(1, new LambdaSequence(0, Z::valueOf), n -> Functions.DIGIT_SUM.z(10, n.square()).equals(Functions.DIGIT_SUM.z(10, n.pow(4))));
  }
}
