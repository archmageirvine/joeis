package irvine.oeis.a171;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A171181 n followed by (n - sum of digits of n).
 * @author Gregory Morse
 */
public class A171181 extends LambdaSequence {

  /** Construct the sequence. */
  public A171181() {
    super(0, n -> Z.valueOf(n / 2 - ((n & 1) == 0 ? 0 : Functions.DIGIT_SUM.l(n / 2))));
  }
}
