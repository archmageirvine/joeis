package irvine.oeis.a357;

import irvine.math.partition.PrimeIndexProfiles;
import irvine.oeis.a000.A000027;
import irvine.oeis.partition.PrimeIndexRows;

/**
 * A357139 Take the weakly increasing prime indices of each prime index of n, then concatenate.
 * @author Gregory Morse
 */
public class A357139 extends PrimeIndexRows {
  /** Construct the sequence. */
  public A357139() {
    super(1, new A000027(), PrimeIndexProfiles::secondLevel);
  }
}
