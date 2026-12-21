package irvine.oeis.a158;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A158582 Numbers with at least two zeros in their binary representation.
 * @author Gregory Morse
 */
public class A158582 extends FilterSequence {

  /** Construct the sequence. */
  public A158582() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Z.valueOf(n.toString(2).chars().filter(_digit -> _digit == Character.forDigit(0, 2)).count())
        .compareTo(Z.valueOf(1)) > 0);
  }
}
