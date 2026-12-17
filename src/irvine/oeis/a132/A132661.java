package irvine.oeis.a132;

import irvine.oeis.a000.A000668;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A132661 Mersenne prime M(n) raised to power M(n).
 * @author Georg Fischer, Gregory Morse
 */
public class A132661 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A132661() {
    super(new A000668(), k -> k.pow(k));
  }
}
