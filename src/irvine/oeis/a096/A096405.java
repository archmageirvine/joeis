package irvine.oeis.a096;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A096405 Numbers having an equal number of zeros in their binary and ternary representations.
 * @author Gregory Morse
 */
public class A096405 extends FilterSequence {

  /** Construct the sequence. */
  public A096405() {
    super(1, new LambdaSequence(0, Z::valueOf), n ->
      Z.valueOf(n.toString(2).chars().filter(_digit -> _digit == Character.forDigit(0,
        2)).count()).equals(Z.valueOf(n.toString(3).chars().filter(_digit -> _digit == Character.forDigit(0, 3)).count())));
  }
}
