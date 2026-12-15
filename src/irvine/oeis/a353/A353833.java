package irvine.oeis.a353;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A353833
 * @author Gregory Morse
 */
public class A353833 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A353833() {
    super(true, p -> Arrays.stream(runSums(p)).distinct().count() == 1);
  }
}
