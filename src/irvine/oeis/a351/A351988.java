package irvine.oeis.a351;

import irvine.oeis.a001.A001477;
import irvine.oeis.transform.FactorialBaseDigits;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A351988 In the factorial base expansion of n, arrange digits in decreasing order.
 * @author Gregory Morse
 */
public class A351988 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A351988() {
    super(0, new A001477(), n -> FactorialBaseDigits.sortDescending(n));
  }
}
