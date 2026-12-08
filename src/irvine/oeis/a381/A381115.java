package irvine.oeis.a381;

import irvine.oeis.FilterSequence;

/**
 * A381115 Composite terms in A381019 in order of appearance.
 * @author Gregory Morse
 */
public class A381115 extends FilterSequence {

  /** Construct the sequence. */
  public A381115() {
    super(1, new A381019(), COMPOSITE);
  }
}
