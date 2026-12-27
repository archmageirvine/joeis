package irvine.oeis.a326;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitSetRows;

/**
 * A326652 a(n) is the sum of each distinct digit in n, raised to the power of its number of appearances in n.
 * @author Gregory Morse
 */
public class A326652 extends LambdaSequence {

  /** Construct the sequence. */
  public A326652() {
    super(1, DigitSetRows::multiplicityPowers);
  }
}
