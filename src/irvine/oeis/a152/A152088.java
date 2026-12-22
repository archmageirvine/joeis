package irvine.oeis.a152;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A152088 Positive integers k that when written in binary have exactly the same number of (non-leading) 0's as the number of divisors of k.
 * @author Gregory Morse
 */
public class A152088 extends FilterSequence {

  /** Construct the sequence. */
  public A152088() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Z.valueOf(n.toString(2).chars().filter(_digit -> _digit == Character.forDigit(0,
        2)).count()).equals(Functions.SIGMA.z(0, n)));
  }
}
