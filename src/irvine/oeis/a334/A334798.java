package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A334798 Numbers k such that the binary digits of k*(k-1) and k*(k+1) have the same numbers of 0's and the same number of 1's.
 * @author Gregory Morse
 */
public class A334798 extends FilterSequence {

  /** Construct the sequence. */
  public A334798() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Z.valueOf(n.multiply(n
        .subtract(1)).toString(2).chars().filter(_digit -> _digit == Character.forDigit(0,
        2)).count()).equals(Z.valueOf(n.multiply(n
        .add(1)).toString(2).chars().filter(_digit -> _digit == Character.forDigit(0,
        2)).count())) && Z.valueOf(n.multiply(n
        .subtract(1)).toString(2).chars().filter(_digit -> _digit == Character.forDigit(1,
        2)).count()).equals(Z.valueOf(n.multiply(n
        .add(1)).toString(2).chars().filter(_digit -> _digit == Character.forDigit(1, 2)).count())));
  }
}
