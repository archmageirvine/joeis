package irvine.oeis.a256;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A256381 Numbers n such that n-3 and n+3 are semiprimes.
 * @author Gregory Morse
 */
public class A256381 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A256381() {
    super(1, new FilterSequence(1, new A001358(), k -> Predicates.SEMIPRIME.is(k.add(6))), k -> k.add(3));
  }
}
