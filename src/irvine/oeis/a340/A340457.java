package irvine.oeis.a340;

import irvine.oeis.FilterSequence;
import irvine.oeis.a067.A067459;

/**
 * A340457 Squares in A067459.
 * @author Georg Fischer
 */
public class A340457 extends FilterSequence {

  /** Construct the sequence. */
  public A340457() {
    super(1, new A067459(), SQUARE);
  }
}
