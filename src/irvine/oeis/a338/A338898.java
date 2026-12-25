package irvine.oeis.a338;

import irvine.math.partition.PrimeIndexProfiles;
import irvine.oeis.a001.A001358;
import irvine.oeis.partition.PrimeIndexRows;

/**
 * A338898 Concatenated sequence of prime indices of semiprimes (A001358).
 * @author Gregory Morse
 */
public class A338898 extends PrimeIndexRows {
  /** Construct the sequence. */
  public A338898() {
    super(1, new A001358(), PrimeIndexProfiles::parts);
  }
}
