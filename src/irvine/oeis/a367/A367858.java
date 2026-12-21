package irvine.oeis.a367;

import irvine.oeis.PrimeIndexRows;

/**
 * A367858 Irregular triangle read by rows where row n is the multiset multiplicity cokernel (MMC) of the multiset of prime indices of n.
 * @author Gregory Morse
 */
public class A367858 extends PrimeIndexRows {

  /** Construct the sequence. */
  public A367858() {
    super(1, p -> A367579.kernel(p, true));
  }
}
