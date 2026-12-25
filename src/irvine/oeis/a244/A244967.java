package irvine.oeis.a244;

import irvine.oeis.a141.A141285;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A244967 A141285(n) - 1.
 * @author Gregory Morse
 */
public class A244967 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A244967() {
    super(1, new A141285(), k -> k.subtract(1));
  }
}
