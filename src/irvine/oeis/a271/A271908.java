package irvine.oeis.a271;

import irvine.oeis.a186.A186434;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A271908 a(n) = A186434(n)/4.
 * @author Gregory Morse
 */
public class A271908 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A271908() {
    super(1, new A186434(), t -> t.shiftRight(2));
  }
}
