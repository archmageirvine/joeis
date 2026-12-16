package irvine.oeis.a387;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A387119 Numbers whose prime indices all have exactly 2 divisors in common.
 * @author Gregory Morse
 */
public class A387119 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A387119() {
    super(false, p -> prime(Arrays.stream(p).reduce(0, (a, b) -> Functions.GCD.i(a, b))));
  }
}
