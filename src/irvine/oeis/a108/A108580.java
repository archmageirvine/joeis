package irvine.oeis.a108;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A108580 Numbers whose sum of bits when written in binary &gt; sum of decimal digits.
 * @author Gregory Morse
 */
public class A108580 extends FilterSequence {

  /** Construct the sequence. */
  public A108580() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.DIGIT_SUM.z(2, n).compareTo(Functions.DIGIT_SUM.z(10, n)) > 0);
  }
}
