package irvine.oeis.a383;

import java.util.Arrays;

import irvine.oeis.PrimeIndexRows;

/**
 * A383534 Irregular triangle read by rows where row n lists the positive first differences of the 0-prepended prime indices of n.
 * @author Gregory Morse
 */
public class A383534 extends PrimeIndexRows {

  /** Construct the sequence. */
  public A383534() {
    super(1, p -> Arrays.stream(differences(reverse(p), true)).filter(k -> k > 0).toArray());
  }
}
