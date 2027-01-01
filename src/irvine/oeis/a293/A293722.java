package irvine.oeis.a293;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A293722 Number of distinct nonempty subsequences of the binary expansion of n.
 * @author Gregory Morse
 */
public class A293722 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A293722() {
    super(0, new A293170(), n -> n.subtract(1));
  }
}
