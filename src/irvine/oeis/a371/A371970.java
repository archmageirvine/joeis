package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A371970 Exponents k such that the binary expansion of 3^k has an even number of ones.
 * @author Gregory Morse
 */
public class A371970 extends FilterSequence {

  /** Construct the sequence. */
  public A371970() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Z.valueOf(Z.valueOf(3).pow(n).toString(2).chars().filter(_digit -> _digit == Character.forDigit(1,
        2)).count()).isEven());
  }
}
