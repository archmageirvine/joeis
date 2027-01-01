package irvine.oeis.a256;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A256382 Numbers n such that n-4 and n+4 are semiprimes.
 * @author Gregory Morse
 */
public class A256382 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A256382() {
    super(1, new FilterSequence(1, new A001358(), k -> Predicates.SEMIPRIME.is(k.add(8))), k -> k.add(4));
  }
}
