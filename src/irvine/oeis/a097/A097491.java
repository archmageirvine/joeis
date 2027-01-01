package irvine.oeis.a097;

import irvine.oeis.FilterSequence;
import irvine.oeis.a079.A079164;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A097491 Primes which are two greater than the terms of A079164.
 * @author Gregory Morse
 */
public class A097491 extends FilterSequence {

  /** Construct the sequence. */
  public A097491() {
    super(1, new SimpleTransformSequence(new A079164(), v -> v.add(2)), PRIME);
  }
}
