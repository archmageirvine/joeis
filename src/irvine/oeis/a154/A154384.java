package irvine.oeis.a154;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005408;

/**
 * A154384 Odd nonprimes with odd sum of digits.
 * @author Gregory Morse
 */
public class A154384 extends FilterSequence {

  /** Construct the sequence. */
  public A154384() {
    super(1, new A005408(), n -> !n.isProbablePrime() && Functions.DIGIT_SUM.z(n).isOdd());
  }
}
