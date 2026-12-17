package irvine.oeis.a355;

import irvine.oeis.PrimeIndexRows;

/**
 * A355533 Irregular triangle read by rows where row n lists the differences between adjacent prime indices of n; if n is prime(k), then row n is just (k).
 * @author Gregory Morse
 */
public class A355533 extends PrimeIndexRows {

  /** Construct the sequence. */
  public A355533() {
    super(2, p -> p.length == 1 ? p : differences(reverse(p), false));
  }
}
