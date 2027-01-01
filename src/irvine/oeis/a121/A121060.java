package irvine.oeis.a121;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A121060 Sum of the first n digits to the right of the decimal expansion of 1/n.
 * @author Gregory Morse
 */
public class A121060 extends LambdaSequence {

  /** Construct the sequence. */
  public A121060() {
    super(1, n -> n == 1 ? Z.ZERO : Functions.DIGIT_SUM.z(Z.TEN.pow(n).divide(n)));
  }
}
