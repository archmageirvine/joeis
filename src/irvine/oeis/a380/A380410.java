package irvine.oeis.a380;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A380410 Numbers with greater product of prime indices than sum of prime factors.
 * @author Gregory Morse
 */
public class A380410 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A380410() {
    super(true, p -> product(p) > Arrays.stream(p).mapToLong(k -> Functions.PRIME.l(k)).sum());
  }
}
