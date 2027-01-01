package irvine.oeis.a387;

import irvine.oeis.FilterSequence;
import irvine.oeis.a050.A050384;

/**
 * A387460 Composite cyclic numbers (subset of A050384) that are of the form 4n+1.
 * @author Gregory Morse
 */
public class A387460 extends FilterSequence {

  /** Construct the sequence. */
  public A387460() {
    super(1, new A050384(), k -> !k.isOne() && k.mod(4) == 1);
  }
}
