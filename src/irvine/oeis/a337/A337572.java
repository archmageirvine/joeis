package irvine.oeis.a337;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A337572 Numbers having at least one 4 in their representation in base 5.
 * @author Gregory Morse
 */
public class A337572 extends FilterSequence {

  /** Construct the sequence. */
  public A337572() {
    super(1, new LambdaSequence(0, Z::valueOf), n ->
      Z.valueOf(n.toString(5).chars().filter(_digit -> _digit == Character.forDigit(4, 5)).count())
        .compareTo(Z.valueOf(0)) > 0);
  }
}
