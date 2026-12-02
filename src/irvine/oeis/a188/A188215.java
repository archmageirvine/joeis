package irvine.oeis.a188;

import irvine.oeis.a006.A006257;
import irvine.oeis.a080.A080791;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A188215 Starting with an empty list, n is inserted after the a(n)th element such that the binary representations of the list's elements are always sorted lexicographically.
 * @author Gregory Morse
 */
public class A188215 extends PairTransformSequence {

  /** Construct the sequence. */
  public A188215() {
    super(0, new A080791(), new A006257(), (n, u, v) -> u.add(v));
  }
}
