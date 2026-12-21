package irvine.oeis.a358;

import irvine.oeis.PrimeIndexRows;

/**
 * A358105 Unreduced denominator of the n-th divisible pair, where pairs are ordered by Heinz number. Lesser prime index of A318990(n).
 * @author Gregory Morse
 */
public class A358105 extends PrimeIndexRows {

  /** Construct the sequence. */
  public A358105() {
    super(1, p -> p.length == 2 && p[0] % p[1] == 0 ? new int[] {p[1]} : new int[0]);
  }
}
