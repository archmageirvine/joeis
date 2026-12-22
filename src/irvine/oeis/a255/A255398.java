package irvine.oeis.a255;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A255398 Numbers k such that k^2 lacks the digit 1 in its decimal expansion.
 * @author Gregory Morse
 */
public class A255398 extends FilterSequence {

  /** Construct the sequence. */
  public A255398() {
    super(1, new LambdaSequence(0, Z::valueOf), n ->
      Z.valueOf(n.pow(2).toString(10).chars().filter(_digit -> _digit == Character.forDigit(1,
        10)).count()).equals(Z.valueOf(0)));
  }
}
