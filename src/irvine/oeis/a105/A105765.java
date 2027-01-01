package irvine.oeis.a105;

import irvine.oeis.FilterSequence;
import irvine.oeis.a074.A074048;

/**
 * A105765 Prime Lucas 5-step numbers, A074048.
 * @author Gregory Morse
 */
public class A105765 extends FilterSequence {

  /** Construct the sequence. */
  public A105765() {
    super(1, new A074048().skip(1), PRIME);
  }
}
