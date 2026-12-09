package irvine.oeis.a125;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A125014 Numbers k for which nontrivial positive magic squares of exactly 7 different orders with magic sum k exist. For a definition of nontrivial positive magic squares, see A125005.
 * exist. For a definition of nontrivial positive magic squares, see A125005.
 * @author Gregory Morse
 */
public class A125014 extends FilterSequence {

  /** Construct the sequence. */
  public A125014() {
    super(1, new A000027(), n -> A125005.count(n.longValueExact()).equals(Z.valueOf(7)));
  }
}
