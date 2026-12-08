package irvine.oeis.a251;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a098.A098550;

/**
 * A251392 Indices of nonprimes in A098550.
 * @author Gregory Morse
 */
public class A251392 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A251392() {
    super(1, 1, new A098550(), NONPRIME);
  }
}
