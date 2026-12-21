package irvine.oeis.a177;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A177869 Integers divisible by their number of digits in binary.
 * @author Gregory Morse
 */
public class A177869 extends FilterSequence {

  /** Construct the sequence. */
  public A177869() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> new Q(n, Math.max(1, Functions.DIGIT_LENGTH.i(2, n))).isInteger());
  }
}
