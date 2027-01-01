package irvine.oeis.a105;

import irvine.oeis.FilterSequence;
import irvine.oeis.a073.A073817;

/**
 * A105763 Prime Lucas 4-step numbers, A073817.
 * @author Gregory Morse
 */
public class A105763 extends FilterSequence {

  /** Construct the sequence. */
  public A105763() {
    super(1, new A073817(), PRIME);
  }
}
