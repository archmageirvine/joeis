package irvine.oeis.a131;

import irvine.oeis.FilterNumberSequence;

/**
 * A131862 Numbers m such that A131852(m) &gt; 0.
 * @author Gregory Morse
 */
public class A131862 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A131862() {
    super(1, 0, k -> A131851.imaginary(k) > 0);
  }
}
