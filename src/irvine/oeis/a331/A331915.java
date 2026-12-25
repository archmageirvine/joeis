package irvine.oeis.a331;

import irvine.math.partition.PrimeIndexProfiles;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A331915 Numbers with exactly one prime prime index, counted with multiplicity.
 * @author Gregory Morse
 */
public class A331915 extends FilterSequence {
  /** Construct the sequence. */
  public A331915() {
    super(1, new A000027(), k -> PrimeIndexProfiles.primeParts(k) == 1);
  }
}
