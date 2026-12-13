package irvine.oeis.a219;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A219647 Positions of zeros in A219649.
 * @author Gregory Morse
 */
public class A219647 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A219647() {
    super(0, new A219646(), (n, v) -> v.add(n));
  }
}
