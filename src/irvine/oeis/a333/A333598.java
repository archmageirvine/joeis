package irvine.oeis.a333;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A333598 Numbers m such that m! has a palindromic number of decimal digits.
 * @author Gregory Morse
 */
public class A333598 extends FilterSequence {

  /** Construct the sequence. */
  public A333598() {
    super(1, new LambdaSequence(0, Z::valueOf), n ->
      Functions.REVERSE.z(10, Z.valueOf(Math.max(1, Functions.DIGIT_LENGTH.i(10,
        Functions.FACTORIAL.z(n))))).equals(Z.valueOf(Math.max(1, Functions.DIGIT_LENGTH.i(10,
        Functions.FACTORIAL.z(n))))));
  }
}
