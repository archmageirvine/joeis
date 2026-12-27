package irvine.oeis.a329;

import irvine.oeis.FilterSequence;
import irvine.oeis.a006.A006995;
import irvine.oeis.transform.DivisorDigitFunctions;

/**
 * A329419 Numbers all of whose divisors are binary palindromes.
 * @author Gregory Morse
 */
public class A329419 extends FilterSequence {

  /** Construct the sequence. */
  public A329419() {
    super(1, new A006995().skip(1), DivisorDigitFunctions::allPalindromic);
  }
}
