package irvine.oeis.a144;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A144145 A positive integer k is included if n contains the same number of 0's as 1's when represented in binary and the number of 0's (or the number of 1's) divides k.
 * @author Gregory Morse
 */
public class A144145 extends FilterSequence {

  /** Construct the sequence. */
  public A144145() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Z.valueOf(n.toString(2).chars().filter(_digit -> _digit == Character.forDigit(0,
        2)).count()).equals(Z.valueOf(n.toString(2).chars().filter(_digit -> _digit == Character.forDigit(1, 2)).count())) && n.mod(Z.valueOf(n.toString(2).chars().filter(_digit -> _digit == Character.forDigit(0, 2)).count())).equals(Z.valueOf(0)));
  }
}
