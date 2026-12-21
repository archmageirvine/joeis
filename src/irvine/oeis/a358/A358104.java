package irvine.oeis.a358;

import irvine.oeis.PrimeIndexRows;

/**
 * A358104 Unreduced numerator of the n-th divisible pair, where pairs are ordered by Heinz number. Greater prime index of A318990(n).
 * @author Gregory Morse
 */
public class A358104 extends PrimeIndexRows {

  /** Construct the sequence. */
  public A358104() {
    super(1, p -> p.length == 2 && p[0] % p[1] == 0 ? new int[] {p[0]} : new int[0]);
  }
}
