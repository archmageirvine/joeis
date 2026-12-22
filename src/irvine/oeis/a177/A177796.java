package irvine.oeis.a177;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A177796 Numbers n such that number of 1's in binary representation of n-th prime = number of 0's in binary representation of n-th prime.
 * @author Gregory Morse
 */
public class A177796 extends FilterSequence {

  /** Construct the sequence. */
  public A177796() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      new Q(Z.valueOf(Functions.PRIME.z(n).toString(2).chars().filter(_digit -> _digit == Character.forDigit(1, 2)).count())).equals(new Q(Math.max(1, Functions.DIGIT_LENGTH.i(2, Functions.PRIME.z(n))), 2)));
  }
}
