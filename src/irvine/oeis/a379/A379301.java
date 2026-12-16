package irvine.oeis.a379;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A379301 Positive integers whose prime indices include a unique composite number.
 * @author Gregory Morse
 */
public class A379301 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A379301() {
    super(false, p -> Arrays.stream(p).filter(v -> v > 1 && !prime(v)).count() == 1);
  }
}
