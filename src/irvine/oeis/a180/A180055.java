package irvine.oeis.a180;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A180055 Numbers k such that in binary expansion, the number of 1's in 5*k is less than the number of 1's in k.
 * @author Gregory Morse
 */
public class A180055 extends FilterSequence {

  /** Construct the sequence. */
  public A180055() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Z.valueOf(n.multiply(5).toString(2).chars().filter(_digit -> _digit == Character.forDigit(1,
        2)).count())
        .compareTo(Z.valueOf(n.toString(2).chars().filter(_digit -> _digit == Character.forDigit(1,
        2)).count())) < 0);
  }
}
