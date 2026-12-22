package irvine.oeis.a139;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A139819 Complement of repdigit numbers A010785.
 * @author Gregory Morse
 */
public class A139819 extends FilterSequence {

  /** Construct the sequence. */
  public A139819() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.DISTINCT_DIGIT_COUNT.z(10, n).compareTo(Z.valueOf(1)) > 0);
  }
}
