package irvine.oeis.a400;

import irvine.oeis.CompositionWordFilter;

/**
 * A400765 Numbers k such that the k-th composition in standard order is an even-length palindrome. Positions of even-length palindromes in A066099.
 * @author Gregory Morse
 */
public class A400765 extends CompositionWordFilter {

  /** Construct the sequence. */
  public A400765() {
    super(1, p -> (p.length & 1) == 0 && palindrome(p));
  }
}
