package irvine.oeis.a352;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.ReciprocalDigitSequence;

/**
 * A352153 Smallest digit in the decimal expansion of 1/n, ignoring leading and trailing 0's.
 * @author Gregory Morse
 */
public class A352153 extends LambdaSequence {

  /** Construct the sequence. */
  public A352153() {
    super(1, n -> Z.valueOf(Integer.numberOfTrailingZeros(ReciprocalDigitSequence.digits(n))));
  }
}
