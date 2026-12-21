package irvine.oeis.a134;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A134843 Numbers n not divisible by 10 such that n^2 contains a 0.
 * @author Gregory Morse
 */
public class A134843 extends FilterSequence {

  /** Construct the sequence. */
  public A134843() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      !n.mod(Z.valueOf(10)).equals(Z.valueOf(0)) && (Z.valueOf(n
        .pow(2).toString(10).chars().filter(_digit -> _digit == Character.forDigit(0, 10)).count())
        .compareTo(Z.valueOf(0)) > 0));
  }
}
