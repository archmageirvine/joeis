package irvine.oeis.a343;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.TernaryWord;

/**
 * A343230 A binary encoding of the digits "0" in balanced ternary representation of n.
 * @author Gregory Morse
 */
public class A343230 extends LambdaSequence {

  /** Construct the sequence. */
  public A343230() {
    super(0, n -> TernaryWord.mask(n, 0));
  }
}
