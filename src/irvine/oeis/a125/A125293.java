package irvine.oeis.a125;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A125293 Numbers with at least one 1 and one 2 in ternary representation.
 * @author Gregory Morse
 */
public class A125293 extends FilterSequence {

  /** Construct the sequence. */
  public A125293() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      (Z.valueOf(n.toString(3).chars().filter(_digit -> _digit == Character.forDigit(1, 3)).count())
        .compareTo(Z.valueOf(0)) > 0) && (Z.valueOf(n.toString(3).chars().filter(_digit -> _digit == Character.forDigit(2, 3)).count()).compareTo(Z.valueOf(0)) > 0));
  }
}
