package irvine.oeis.a325;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A325708 Numbers n whose prime indices cover an initial interval of positive integers and include all prime exponents of n.
 * @author Gregory Morse
 */
public class A325708 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A325708() {
    super(true, p -> p[0] == runs(p).length && Arrays.stream(runs(p)).allMatch(k -> k <= p[0]));
  }
}
