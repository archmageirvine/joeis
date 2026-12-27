package irvine.oeis.a170;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A170827 Sum of digits after the decimal point in the decimal expansion of (3/2)^n.
 * @author Gregory Morse
 */
public class A170827 extends LambdaSequence {

  /** Construct the sequence. */
  public A170827() {
    super(0, n -> Functions.DIGIT_SUM.z(Z.valueOf(15).modPow(Z.valueOf(n), Z.TEN.pow(n))));
  }
}
