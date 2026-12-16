package irvine.oeis.a353;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A353839 Numbers whose prime indices do not have all distinct run-sums.
 * @author Gregory Morse
 */
public class A353839 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A353839() {
    super(false, p -> !distinct(runSums(p)));
  }
}
