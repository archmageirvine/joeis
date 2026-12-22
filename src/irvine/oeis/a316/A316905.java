package irvine.oeis.a316;

import irvine.oeis.InverseSequence;

/**
 * A316905 a(n) is the index of the first occurrence of n in A316774.
 * @author Gregory Morse
 */
public class A316905 extends InverseSequence {

  /** Construct the sequence. */
  public A316905() {
    super(0, 0, new A316774(), 0);
  }
}
