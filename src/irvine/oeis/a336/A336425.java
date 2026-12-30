package irvine.oeis.a336;

import java.util.Arrays;

import irvine.oeis.transform.FactorizationStatistic;

/**
 * A336425 Number of ways to choose a divisor with distinct prime exponents of a divisor with distinct prime exponents of n!.
 * @author Gregory Morse
 */
public class A336425 extends FactorizationStatistic {

  /** Construct the sequence. */
  public A336425() {
    super(true, fs -> A336421.count(Arrays.stream(fs.toZArray()).mapToInt(fs::getExponent).sorted().toArray()));
  }
}
