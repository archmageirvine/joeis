package irvine.oeis.a192;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A192086 Numbers n such that the binary weight (A000120) of n^3 is less than the binary weight of n^2.
 * @author Gregory Morse
 */
public class A192086 extends FilterSequence {

  /** Construct the sequence. */
  public A192086() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Z.valueOf(n.pow(3).toString(2).chars().filter(_digit -> _digit == Character.forDigit(1,
        2)).count()).compareTo(Z.valueOf(n
        .square().toString(2).chars().filter(_digit -> _digit == Character.forDigit(1, 2)).count())) < 0);
  }
}
