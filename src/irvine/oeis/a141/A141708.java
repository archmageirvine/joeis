package irvine.oeis.a141;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A141708 Least positive multiple of 2n-1 which is palindromic in base 2.
 * @author Gregory Morse
 */
public class A141708 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A141708() {
    super(1, new A141707(), (k, n) -> n.multiply(2L * k - 1));
  }
}
