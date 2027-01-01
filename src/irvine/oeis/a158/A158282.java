package irvine.oeis.a158;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002808;

/**
 * A158282 Composite numbers k such that prime = abs(smallest digit of k - sum of all the other digits of k).
 * @author Gregory Morse
 */
public class A158282 extends FilterSequence {

  /** Construct the sequence. */
  public A158282() {
    super(1, new A002808(), n -> Functions.DIGIT_SUM.z(n).subtract(Functions.DIGIT_MIN.z(n).multiply2()).abs().isProbablePrime());
  }
}
