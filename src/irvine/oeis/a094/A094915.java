package irvine.oeis.a094;

import irvine.oeis.FilterSequence;
import irvine.oeis.a090.A090822;

/**
 * A094915 Omit the 1's from A090822.
 * @author Gregory Morse
 */
public class A094915 extends FilterSequence {

  /** Construct the sequence. */
  public A094915() {
    super(1, new A090822(), n -> !n.isOne());
  }
}
