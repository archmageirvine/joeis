package irvine.oeis.a162;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A162719 A positive integer n is included if n in binary contains as many 0's as the number of 1's in the binary representation of n+1, and if n in binary contains as many 1's as the number of 0's in the binary representation of n+1.
 * @author Gregory Morse
 */
public class A162719 extends FilterSequence {

  /** Construct the sequence. */
  public A162719() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Z.valueOf(n.toString(2).chars().filter(_digit -> _digit == Character.forDigit(0,
        2)).count()).equals(Z.valueOf(n
        .add(1).toString(2).chars().filter(_digit -> _digit == Character.forDigit(1,
        2)).count())) && Z.valueOf(n.toString(2).chars().filter(_digit -> _digit == Character.forDigit(1,
        2)).count()).equals(Z.valueOf(n
        .add(1).toString(2).chars().filter(_digit -> _digit == Character.forDigit(0, 2)).count())));
  }
}
