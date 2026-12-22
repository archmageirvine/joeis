package irvine.oeis.a337;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A337239 Numbers having at least one 7 in their representation in base 8.
 * @author Gregory Morse
 */
public class A337239 extends FilterSequence {

  /** Construct the sequence. */
  public A337239() {
    super(1, new LambdaSequence(0, Z::valueOf), n ->
      Z.valueOf(n.toString(8).chars().filter(_digit -> _digit == Character.forDigit(7, 8)).count())
        .compareTo(Z.valueOf(0)) > 0);
  }
}
