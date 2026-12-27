package irvine.oeis.a094;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A094694 Numbers having in binary representation more 1s than their squares.
 * @author Gregory Morse
 */
public class A094694 extends FilterSequence {

  /** Construct the sequence. */
  public A094694() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Z.valueOf(n.toString(2).chars().filter(_digit -> _digit == Character.forDigit(1, 2)).count())
        .compareTo(Z.valueOf(n.square().toString(2).chars().filter(_digit -> _digit == Character.forDigit(1,
        2)).count())) > 0);
  }
}
