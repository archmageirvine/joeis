package irvine.oeis.a227;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A227361 If n is even, then a(n) = n + bitsum(n), else a(n) = n - bitsum(n), where bitsum(n) is the count of binary 1's in n, A000120.
 * @author Gregory Morse
 */
public class A227361 extends LambdaSequence {

  /** Construct the sequence. */
  public A227361() {
    super(0, n ->
      Z.NEG_ONE.pow(n)
        .multiply(Z.valueOf(n).toString(2).chars().filter(_digit -> _digit == Character.forDigit(1,
        2)).count()).add(n));
  }
}
