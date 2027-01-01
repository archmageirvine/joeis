package irvine.oeis.a382;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A382451 Centered pentagonal numbers which are the products of four distinct primes.
 * @author Gregory Morse
 */
public class A382451 extends FilterSequence {

  /** Construct the sequence. */
  public A382451() {
    super(1, new SimpleTransformSequence(0, new A000217(), t -> t.multiply(5).add(1)),
      n -> Functions.OMEGA.i(n) == 4 && Predicates.SQUARE_FREE.is(n));
  }
}
