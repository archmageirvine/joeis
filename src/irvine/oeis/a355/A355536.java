package irvine.oeis.a355;

import irvine.oeis.PrimeIndexRows;

/**
 * A355536 Irregular triangle read by rows where row n lists the differences between adjacent prime indices of n; if n is prime, row n is empty.
 * @author Gregory Morse
 */
public class A355536 extends PrimeIndexRows {

  /** Construct the sequence. */
  public A355536() {
    super(2, p -> differences(reverse(p), false));
  }
}
