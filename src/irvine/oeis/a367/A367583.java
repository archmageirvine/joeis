package irvine.oeis.a367;

import java.util.Arrays;

import irvine.oeis.PrimeIndexStatistics;

/**
 * A367583 Greatest element in row n of A367579 (multiset multiplicity kernel).
 * @author Gregory Morse
 */
public class A367583 extends PrimeIndexStatistics {

  /** Construct the sequence. */
  public A367583() {
    super(1, p -> Arrays.stream(A367579.kernel(p, false)).max().orElse(0));
  }
}
