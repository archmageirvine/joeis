package irvine.oeis.a337;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A337141 Numbers having at least one 6 in their representation in base 7.
 * @author Gregory Morse
 */
public class A337141 extends FilterSequence {

  /** Construct the sequence. */
  public A337141() {
    super(1, new LambdaSequence(0, Z::valueOf), n ->
      Z.valueOf(n.toString(7).chars().filter(_digit -> _digit == Character.forDigit(6, 7)).count())
        .compareTo(Z.valueOf(0)) > 0);
  }
}
