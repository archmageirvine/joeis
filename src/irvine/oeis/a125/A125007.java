package irvine.oeis.a125;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A125007 Numbers k for which no nontrivial positive magic squares with magic sum k exist. For a definition of nontrivial positive magic squares, see A125005.
 * nontrivial positive magic squares, see A125005.
 * @author Gregory Morse
 */
public class A125007 extends FilterSequence {

  /** Construct the sequence. */
  public A125007() {
    super(1, new A001477(), n -> A125005.count(n.longValueExact()).isZero());
  }
}
