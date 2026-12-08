package irvine.oeis.a302;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LudicSieve;
import irvine.oeis.a000.A000027;

/**
 * A302038 Semiludic numbers or "Ludic semiprimes": numbers n for which A302037(n) = 2.
 * @author Gregory Morse
 */
public class A302038 extends FilterSequence {

  /** Construct the sequence. */
  public A302038() {
    this(new LudicSieve());
  }

  private A302038(final LudicSieve sieve) {
    super(1, new A000027(), n -> sieve.factorCount(n, false).equals(Z.TWO));
  }
}
