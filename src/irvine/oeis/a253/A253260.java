package irvine.oeis.a253;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000290;
import irvine.oeis.a125.A125134;

/**
 * A253260 Brazilian squares.
 * @author Gregory Morse
 */
public class A253260 extends FilterSequence {

  /** Construct the sequence. */
  public A253260() {
    super(1, new A000290().skip(1), n -> A125134.representations(n.longValueExact()) > 0);
  }
}
