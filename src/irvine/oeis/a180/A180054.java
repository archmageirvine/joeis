package irvine.oeis.a180;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A180054 In binary expansion, number of 1's in 3n is less than in n.
 * @author Gregory Morse
 */
public class A180054 extends FilterSequence {

  /** Construct the sequence. */
  public A180054() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Z.valueOf(n.multiply(3).toString(2).chars().filter(_digit -> _digit == Character.forDigit(1,
        2)).count())
        .compareTo(Z.valueOf(n.toString(2).chars().filter(_digit -> _digit == Character.forDigit(1,
        2)).count())) < 0);
  }
}
