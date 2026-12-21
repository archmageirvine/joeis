package irvine.oeis.a340;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.oeis.PrimeIndexStatistics;

/**
 * A340928 Least image of A001222 applied to the prime indices of n.
 * @author Gregory Morse
 */
public class A340928 extends PrimeIndexStatistics {

  /** Construct the sequence. */
  public A340928() {
    super(1, p -> Arrays.stream(p).map(k -> Functions.BIG_OMEGA.i(k)).min().orElse(0));
  }
}
