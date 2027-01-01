package irvine.oeis.a105;

import irvine.oeis.FilterSequence;
import irvine.oeis.a074.A074584;

/**
 * A105767 Prime Lucas 6-step numbers, A074584.
 * @author Gregory Morse
 */
public class A105767 extends FilterSequence {

  /** Construct the sequence. */
  public A105767() {
    super(1, new A074584(), PRIME);
  }
}
