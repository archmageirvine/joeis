package irvine.oeis.a343;

import irvine.oeis.FilterSequence;
import irvine.oeis.a093.A093641;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A343976 Primes that are the sum of two consecutive terms of A093641.
 * @author Gregory Morse
 */
public class A343976 extends FilterSequence {

  /** Construct the sequence. */
  public A343976() {
    super(1, new TupleTransformSequence(1, (n, v) -> v[0].add(v[1]), "", new A093641(), TupleTransformSequence.PREVIOUS), PRIME);
  }
}
