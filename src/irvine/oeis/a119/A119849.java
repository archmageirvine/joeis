package irvine.oeis.a119;

import irvine.oeis.FilterSequence;

/**
 * A119849 Nonzero values of A119842, in order of appearance.
 * @author Gregory Morse
 */
public class A119849 extends FilterSequence {

  /** Construct the sequence. */
  public A119849() {
    super(new A119842(), NONZERO);
  }
}
