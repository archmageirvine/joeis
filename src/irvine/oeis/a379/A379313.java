package irvine.oeis.a379;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A379313
 * @author Gregory Morse
 */
public class A379313 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A379313() {
    super(false, p -> Arrays.stream(p).anyMatch(v -> v == 1 || prime(v)));
  }
}
