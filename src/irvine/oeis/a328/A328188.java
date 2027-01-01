package irvine.oeis.a328;

import irvine.math.function.Functions;

/**
 * A328188 Number of strict integer partitions of n with all pairs of consecutive parts relatively prime.
 * @author Gregory Morse
 */
public class A328188 extends A328171 {

  /** Construct the sequence. */
  public A328188() {
    super(0, (a, b) -> a > b && Functions.GCD.i(a, b) == 1);
  }
}
