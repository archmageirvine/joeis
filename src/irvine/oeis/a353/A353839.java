package irvine.oeis.a353;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A353839
 * @author Gregory Morse
 */
public class A353839 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A353839() {
    super(false, p -> !distinct(runSums(p)));
  }
}
