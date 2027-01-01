package irvine.oeis.a105;

import irvine.oeis.FilterSequence;
import irvine.oeis.a104.A104621;

/**
 * A105768 Prime Lucas 7-step numbers, A104621.
 * @author Gregory Morse
 */
public class A105768 extends FilterSequence {

  /** Construct the sequence. */
  public A105768() {
    super(1, new A104621().skip(1), PRIME);
  }
}
