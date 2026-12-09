package irvine.oeis.a125;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A125008 Numbers k for which nontrivial positive magic squares of exactly one order with magic sum k exist. For a definition of nontrivial positive magic squares, see A125005.
 * definition of nontrivial positive magic squares, see A125005.
 * @author Gregory Morse
 */
public class A125008 extends FilterSequence {

  /** Construct the sequence. */
  public A125008() {
    super(1, new A000027(), n -> A125005.count(n.longValueExact()).equals(Z.valueOf(1)));
  }
}
