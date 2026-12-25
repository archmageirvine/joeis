package irvine.oeis.a175;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A175664 Greater of twin semiprimes.
 * @author Gregory Morse
 */
public class A175664 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A175664() {
    super(1, new A175648(), v -> v.add(4));
  }
}
