package irvine.oeis.a215;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A215217 Smaller member of a pair of sphenic twins, consecutive integers, each the product of three distinct primes.
 * @author Gregory Morse
 */
public class A215217 extends FilterSequence {

  /** Construct the sequence. */
  public A215217() {
    super(1, new A000027(), k -> Predicates.SQUARE_FREE.is(k) && Functions.BIG_OMEGA.i(k) == 3 && Predicates.SQUARE_FREE.is(k.add(1)) && Functions.BIG_OMEGA.i(k.add(1)) == 3);
  }
}
