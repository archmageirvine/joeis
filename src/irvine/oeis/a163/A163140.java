package irvine.oeis.a163;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A163140 Integers n such that in base 2, 3 `1`'s for each `0`.
 * @author Gregory Morse
 */
public class A163140 extends FilterSequence {

  /** Construct the sequence. */
  public A163140() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Z.valueOf(n.toString(2).chars().filter(_digit -> _digit == Character.forDigit(1,
        2)).count()).equals(Z.valueOf(3)
        .multiply(n.toString(2).chars().filter(_digit -> _digit == Character.forDigit(0, 2)).count())));
  }
}
