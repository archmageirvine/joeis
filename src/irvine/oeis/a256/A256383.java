package irvine.oeis.a256;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A256383 Numbers n such that n-5 and n+5 are semiprimes.
 * @author Gregory Morse
 */
public class A256383 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A256383() {
    super(1, new FilterSequence(1, new A001358(), k -> Predicates.SEMIPRIME.is(k.add(10))), k -> k.add(5));
  }
}
