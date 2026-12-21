package irvine.oeis.a371;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A371283 Heinz numbers of sets of divisors of positive integers. Numbers whose prime indices form the set of divisors of some positive integer.
 * @author Gregory Morse
 */
public class A371283 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A371283() {
    super(false, p -> p[p.length - 1] == 1 && distinct(p) && p.length == Functions.SIGMA0.i(p[0]) && Arrays.stream(p).allMatch(v -> p[0] % v == 0));
  }
}
