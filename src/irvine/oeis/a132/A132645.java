package irvine.oeis.a132;

import irvine.oeis.a000.A000215;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A132645 Fermat number F(n) raised to power F(n).
 * @author Georg Fischer, Gregory Morse
 */
public class A132645 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A132645() {
    super(new A000215(), k -> k.pow(k));
  }
}
