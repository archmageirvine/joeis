package irvine.oeis.a308;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DecimalDigitParity;

/**
 * A308005 A modified Sisyphus function: a(n) = concatenation of (number of odd digits in n) (number of digits in n) (number of even digits in n).
 * @author Gregory Morse
 */
public class A308005 extends LambdaSequence {

  /** Construct the sequence. */
  public A308005() {
    super(0, n -> DecimalDigitParity.describeCounts(Z.valueOf(n), 1, 2, 0));
  }
}
