package irvine.oeis.a161;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A161153 Positive integers that are coprime to their number of digits in binary representation.
 * @author Gregory Morse
 */
public class A161153 extends FilterSequence {

  /** Construct the sequence. */
  public A161153() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.GCD.z(Z.valueOf(Math.max(1, Functions.DIGIT_LENGTH.i(2, n))), n).equals(Z.valueOf(1)));
  }
}
