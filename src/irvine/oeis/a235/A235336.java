package irvine.oeis.a235;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A235336 Numbers having evil number of 1's in their binary representation.
 * @author Gregory Morse
 */
public class A235336 extends FilterSequence {

  /** Construct the sequence. */
  public A235336() {
    super(0, new LambdaSequence(0, Z::valueOf), n ->
      Z.valueOf(Z.valueOf(n.toString(2).chars().filter(_digit -> _digit == Character.forDigit(1,
        2)).count()).toString(2).chars().filter(_digit -> _digit == Character.forDigit(1,
        2)).count()).isEven());
  }
}
