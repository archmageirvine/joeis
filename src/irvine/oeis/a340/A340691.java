package irvine.oeis.a340;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.oeis.PrimeIndexStatistics;

/**
 * A340691 Greatest image of A001222 over the prime indices of n.
 * @author Gregory Morse
 */
public class A340691 extends PrimeIndexStatistics {

  /** Construct the sequence. */
  public A340691() {
    super(1, p -> Arrays.stream(p).map(k -> Functions.BIG_OMEGA.i(k)).max().orElse(0));
  }
}
