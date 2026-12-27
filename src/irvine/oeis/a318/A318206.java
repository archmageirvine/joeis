package irvine.oeis.a318;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.DivisorDigitFunctions;

/**
 * A318206 Numbers having no divisor d &gt; 1 that is a binary palindrome (i.e., an element of A006995).
 * @author Gregory Morse
 */
public class A318206 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A318206() {
    super(1, 1, n -> DivisorDigitFunctions.palindromeCount(n) == 1);
  }
}
