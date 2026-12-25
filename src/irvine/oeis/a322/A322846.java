package irvine.oeis.a322;

import irvine.math.partition.PrimeIndexProfiles;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A322846 Squarefree numbers whose prime indices have no equivalent primes.
 * @author Gregory Morse
 */
public class A322846 extends FilterSequence {
  /** Construct the sequence. */
  public A322846() {
    super(1, new A000027(), k -> SQUAREFREE.test(k) && PrimeIndexProfiles.distinctProfiles(k));
  }
}
