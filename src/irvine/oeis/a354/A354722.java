package irvine.oeis.a354;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.DivisorDigitFunctions;

/**
 * A354722 Composite numbers whose divisors have distinct binary weights (A000120).
 * @author Gregory Morse
 */
public class A354722 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A354722() {
    super(1, 1, n -> DivisorDigitFunctions.uniqueWeights(n));
  }
}
