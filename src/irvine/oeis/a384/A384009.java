package irvine.oeis.a384;

import java.util.Arrays;

import irvine.oeis.PrimeIndexRows;

/**
 * A384009 Irregular triangle read by rows where row n lists the positive first differences of the prime indices of n.
 * @author Gregory Morse
 */
public class A384009 extends PrimeIndexRows {

  /** Construct the sequence. */
  public A384009() {
    super(1, p -> Arrays.stream(differences(reverse(p), false)).filter(k -> k > 0).toArray());
  }
}
