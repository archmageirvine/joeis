package irvine.oeis.a360;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A360248 Numbers for which the prime indices do not have the same median as the distinct prime indices.
 * @author Gregory Morse
 */
public class A360248 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A360248() {
    super(false, p -> median2(p) != median2(Arrays.stream(p).distinct().toArray()));
  }
}
