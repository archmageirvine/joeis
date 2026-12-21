package irvine.oeis.a383;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A383309 Numbers whose prime indices are prime powers &gt; 1 with a common sum of prime indices.
 * @author Gregory Morse
 */
public class A383309 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A383309() {
    super(true, p -> Arrays.stream(p).allMatch(k -> Functions.OMEGA.i(k) == 1) && Arrays.stream(p).mapToLong(k -> sum(indices(k))).distinct().count() == 1);
  }
}
