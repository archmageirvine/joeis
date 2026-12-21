package irvine.oeis.a381;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A381632 Numbers such that (greatest prime exponent) = (sum of distinct prime indices).
 * @author Gregory Morse
 */
public class A381632 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A381632() {
    super(false, p -> Arrays.stream(runs(p)).max().getAsInt() == Arrays.stream(p).distinct().sum());
  }
}
