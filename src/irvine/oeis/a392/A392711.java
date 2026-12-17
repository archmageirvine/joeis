package irvine.oeis.a392;

import irvine.oeis.PrimeIndexRows;

/**
 * A392711 Irregular triangle read by rows where row n lists the 0-based partial alternating sums of the reversed prime indices of n.
 * @author Gregory Morse
 */
public class A392711 extends PrimeIndexRows {

  /** Construct the sequence. */
  public A392711() {
    super(1, p -> alternating(p, false));
  }
}
