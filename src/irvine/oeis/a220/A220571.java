package irvine.oeis.a220;

import irvine.oeis.FilterSequence;
import irvine.oeis.a125.A125134;

/**
 * A220571 Composite numbers that are Brazilian.
 * @author Gregory Morse
 */
public class A220571 extends FilterSequence {

  /** Construct the sequence. */
  public A220571() {
    super(1, new A125134(), COMPOSITE);
  }
}
