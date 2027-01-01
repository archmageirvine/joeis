package irvine.oeis.a328;

import irvine.math.function.Functions;

/**
 * A328172 Number of integer partitions of n with all pairs of consecutive parts relatively prime.
 * @author Gregory Morse
 */
public class A328172 extends A328171 {

  /** Construct the sequence. */
  public A328172() {
    super(0, (a, b) -> Functions.GCD.i(a, b) == 1);
  }
}
