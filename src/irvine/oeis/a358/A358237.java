package irvine.oeis.a358;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A358237 Palindromes of the form k^2 + 2.
 * @author Gregory Morse
 */
public class A358237 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A358237() {
    super(1, new A358207(), n -> n.square().add(2));
  }
}
