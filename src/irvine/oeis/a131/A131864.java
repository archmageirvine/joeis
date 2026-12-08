package irvine.oeis.a131;

import irvine.oeis.FilterNumberSequence;

/**
 * A131864 Numbers m such that A131852(m) &lt; 0.
 * @author Gregory Morse
 */
public class A131864 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A131864() {
    super(1, 0, k -> A131851.imaginary(k) < 0);
  }
}
