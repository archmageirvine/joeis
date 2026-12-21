package irvine.oeis.a356;

import java.util.Arrays;

import irvine.oeis.PrimeIndexStatistics;

/**
 * A356227 Smallest size of a maximal gapless submultiset of the prime indices of n.
 * @author Gregory Morse
 */
public class A356227 extends PrimeIndexStatistics {

  /** Construct the sequence. */
  public A356227() {
    super(1, p -> Arrays.stream(A356226.lengths(p)).min().orElse(0));
  }
}
