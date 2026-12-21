package irvine.oeis.a358;

import irvine.oeis.PrimeIndexRows;

/**
 * A358103 Quotient of the n-th divisible pair, where pairs are ordered by Heinz number. Quotient of prime indices of A318990(n).
 * @author Gregory Morse
 */
public class A358103 extends PrimeIndexRows {

  /** Construct the sequence. */
  public A358103() {
    super(1, p -> p.length == 2 && p[0] % p[1] == 0 ? new int[] {p[0] / p[1]} : new int[0]);
  }
}
