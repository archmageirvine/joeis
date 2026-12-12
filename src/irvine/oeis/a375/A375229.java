package irvine.oeis.a375;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a299.A299090;

/**
 * A375229 Numbers k such that A299090(k) is even.
 * @author Gregory Morse
 */
public class A375229 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A375229() {
    super(1, 1, new A299090(), EVEN);
  }
}
