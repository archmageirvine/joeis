package irvine.oeis.a379;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A379312
 * @author Gregory Morse
 */
public class A379312 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A379312() {
    super(false, p -> Arrays.stream(p).filter(v -> v == 1 || prime(v)).count() == 1);
  }
}
