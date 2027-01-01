package irvine.oeis.a120;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A120497 Positive integers whose number of divisors is a perfect power.
 * @author Gregory Morse
 */
public class A120497 extends FilterSequence {

  /** Construct the sequence. */
  public A120497() {
    super(1, new A000027(), k -> k.isOne() || Predicates.POWER.is(Functions.TAU.z(k)));
  }
}
