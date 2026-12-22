package irvine.oeis.a175;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A175975 Numbers k with the property that k^k has exactly two 1's.
 * @author Gregory Morse
 */
public class A175975 extends FilterSequence {

  /** Construct the sequence. */
  public A175975() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Z.valueOf(n.pow(n).toString(10).chars().filter(_digit -> _digit == Character.forDigit(1,
        10)).count()).equals(Z.valueOf(2)));
  }
}
