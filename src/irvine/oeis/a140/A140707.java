package irvine.oeis.a140;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A140707 A positive integer n is included if n written in binary contains the same number of 0's as the number of distinct primes that divide n.
 * @author Gregory Morse
 */
public class A140707 extends FilterSequence {

  /** Construct the sequence. */
  public A140707() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Z.valueOf(n.toString(2).chars().filter(_digit -> _digit == Character.forDigit(0,
        2)).count()).equals(Functions.OMEGA.z(n)));
  }
}
