package irvine.oeis.a375;

import irvine.oeis.PrimeIndexRows;

/**
 * A375128 Irregular triangle read by rows where row n lists the minima of maximal strictly increasing runs in the weakly increasing prime indices of n.
 * @author Gregory Morse
 */
public class A375128 extends PrimeIndexRows {

  /** Construct the sequence. */
  public A375128() {
    super(1, p -> minima(reverse(p)));
  }
}
