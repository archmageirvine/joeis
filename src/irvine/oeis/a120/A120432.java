package irvine.oeis.a120;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000961;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A120432 Numbers n such that n-1 and n+1 are prime powers.
 * @author Gregory Morse
 */
public class A120432 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A120432() {
    super(1, new FilterSequence(1, new A000961(), k -> Predicates.PRIME_POWER.is(k.add(2))), k -> k.add(1));
  }
}
