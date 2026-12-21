package irvine.oeis.a367;

import java.util.Arrays;

import irvine.oeis.PrimeIndexStatistics;

/**
 * A367587 Least element in row n of A367858 (multiset multiplicity cokernel).
 * @author Gregory Morse
 */
public class A367587 extends PrimeIndexStatistics {

  /** Construct the sequence. */
  public A367587() {
    super(1, p -> Arrays.stream(A367579.kernel(p, true)).min().orElse(0));
  }
}
