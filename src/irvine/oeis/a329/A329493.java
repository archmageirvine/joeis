package irvine.oeis.a329;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A329493 (Sum of digits of (2^n - 11)) - n.
 * @author Gregory Morse
 */
public class A329493 extends LambdaSequence {

  /** Construct the sequence. */
  public A329493() {
    super(4, n -> Functions.DIGIT_SUM.z(Z.ONE.shiftLeft(n).subtract(11)).subtract(n));
  }
}
