package irvine.oeis.a360;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A360573 Odd numbers with exactly three zeros in their binary expansion.
 * @author Gregory Morse
 */
public class A360573 extends FilterSequence {

  /** Construct the sequence. */
  public A360573() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(1)), n ->
      Z.valueOf(n.toString(2).chars().filter(_digit -> _digit == Character.forDigit(0,
        2)).count()).equals(Z.valueOf(3)));
  }
}
