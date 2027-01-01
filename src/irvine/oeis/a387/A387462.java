package irvine.oeis.a387;

import irvine.oeis.FilterSequence;
import irvine.oeis.a050.A050384;

/**
 * A387462 Composite cyclic numbers that are of the form 4n-1.
 * @author Gregory Morse
 */
public class A387462 extends FilterSequence {

  /** Construct the sequence. */
  public A387462() {
    super(1, new A050384(), k -> k.mod(4) == 3);
  }
}
