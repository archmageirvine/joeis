package irvine.oeis.a331;

import irvine.math.partition.PrimeIndexProfiles;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A331914 Numbers with at most one prime prime index, counted with multiplicity.
 * @author Gregory Morse
 */
public class A331914 extends FilterSequence {
  /** Construct the sequence. */
  public A331914() {
    super(1, new A000027(), k -> PrimeIndexProfiles.primeParts(k) <= 1);
  }
}
