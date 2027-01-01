package irvine.oeis.a132;

import irvine.oeis.a141.A141616;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A132169 Irregular triangle read by rows. A141616(n)/4.
 * @author Gregory Morse
 */
public class A132169 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A132169() {
    super(0, new A141616(), k -> k.divide(4));
  }
}
