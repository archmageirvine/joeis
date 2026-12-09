package irvine.oeis.a400;

import irvine.oeis.CompositionWordFilter;

/**
 * A400766 Numbers k such that the k-th composition in standard order is an odd-length palindrome. Positions of odd- length palindromes in A066099.
 * @author Gregory Morse
 */
public class A400766 extends CompositionWordFilter {

  /** Construct the sequence. */
  public A400766() {
    super(1, p -> (p.length & 1) != 0 && palindrome(p));
  }
}
