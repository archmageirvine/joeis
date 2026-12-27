package irvine.oeis.a152;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A152493 Numbers k such that the decimal expansion of 2^k+5^k contains no 0's (probably 58 is last term).
 * @author Gregory Morse
 */
public class A152493 extends FilterSequence {

  /** Construct the sequence. */
  public A152493() {
    super(0, new LambdaSequence(0, Z::valueOf), n ->
      Z.valueOf(Z.TWO.pow(n).add(Z.FIVE
        .pow(n)).toString(10).chars().filter(_digit -> _digit == Character.forDigit(0,
        10)).count()).isZero());
  }
}
