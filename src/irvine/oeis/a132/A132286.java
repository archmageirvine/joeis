package irvine.oeis.a132;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A132286 Odd palindromes with an even number of digits divided by 11.
 * @author Gregory Morse
 */
public class A132286 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A132286() {
    super(1, new A132285(), n -> n.divide(11));
  }
}
