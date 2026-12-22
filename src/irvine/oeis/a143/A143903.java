package irvine.oeis.a143;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A143903 A positive integer k is included if |(number of 0's in binary k) - (number of 1's in binary k)| divides k.
 * @author Gregory Morse
 */
public class A143903 extends FilterSequence {

  /** Construct the sequence. */
  public A143903() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      (Z.valueOf(n.toString(2).chars().filter(_digit -> _digit == Character.forDigit(1, 2)).count())
        .subtract(n.toString(2).chars().filter(_digit -> _digit == Character.forDigit(0,
        2)).count()).abs().compareTo(Z.valueOf(0)) > 0) && n
        .mod(Z.valueOf(n.toString(2).chars().filter(_digit -> _digit == Character.forDigit(1,
        2)).count()).subtract(n.toString(2).chars().filter(_digit -> _digit == Character.forDigit(0,
        2)).count()).abs()).equals(Z.valueOf(0)));
  }
}
