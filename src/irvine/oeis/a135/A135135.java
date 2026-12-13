package irvine.oeis.a135;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a111.A111426;

/**
 * A135135 Numbers k such that A111426(k) is even.
 * @author Gregory Morse
 */
public class A135135 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A135135() {
    super(1, 1, new A111426(), EVEN);
  }
}
