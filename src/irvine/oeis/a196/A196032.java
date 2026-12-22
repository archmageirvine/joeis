package irvine.oeis.a196;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A196032 Numbers having at least one zero in base 4 representation.
 * @author Gregory Morse
 */
public class A196032 extends FilterSequence {

  /** Construct the sequence. */
  public A196032() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Z.valueOf(n.toString(4).chars().filter(_digit -> _digit == Character.forDigit(0, 4)).count())
        .compareTo(Z.valueOf(0)) > 0);
  }
}
