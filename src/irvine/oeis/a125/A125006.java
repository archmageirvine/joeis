package irvine.oeis.a125;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A125006 Numbers k for which nontrivial positive magic squares with magic sum k exist. For a definition of nontrivial positive magic squares, see A125005.
 * nontrivial positive magic squares, see A125005.
 * @author Gregory Morse
 */
public class A125006 extends FilterSequence {

  /** Construct the sequence. */
  public A125006() {
    super(1, new A000027(), n -> !A125005.count(n.longValueExact()).isZero());
  }
}
