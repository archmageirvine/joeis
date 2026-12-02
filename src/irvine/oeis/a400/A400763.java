package irvine.oeis.a400;

import irvine.oeis.a044.A044051;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A400763 Numbers k such that the k-th composition in standard order is a palindrome. Positions of palindromes in A066099.
 * @author Gregory Morse
 */
public class A400763 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A400763() {
    super(1, new A044051(), u -> u.subtract(1));
  }
}
