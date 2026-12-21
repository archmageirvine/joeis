package irvine.oeis.a356;

import java.util.Arrays;

import irvine.oeis.PrimeIndexStatistics;

/**
 * A356228 Greatest size of a gapless submultiset of the prime indices of n.
 * @author Gregory Morse
 */
public class A356228 extends PrimeIndexStatistics {

  /** Construct the sequence. */
  public A356228() {
    super(1, p -> Arrays.stream(A356226.lengths(p)).max().orElse(0));
  }
}
