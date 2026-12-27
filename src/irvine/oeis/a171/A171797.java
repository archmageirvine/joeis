package irvine.oeis.a171;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DecimalDigitParity;

/**
 * A171797 A modified Sisyphus function: a(n) = concatenation of (number of digits in n) (number of even digits) (number of odd digits).
 * @author Gregory Morse
 */
public class A171797 extends LambdaSequence {

  /** Construct the sequence. */
  public A171797() {
    super(0, n -> DecimalDigitParity.describeCounts(Z.valueOf(n), 2, 0, 1));
  }
}
