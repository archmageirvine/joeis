package irvine.oeis.a223;

import java.util.NavigableSet;

import irvine.factor.factor.FermiDirac;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A223490 Smallest Fermi-Dirac factor of n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A223490 extends Sequence1 {

  private final boolean mLargest;
  private long mN = 0;

  /** Construct the sequence. */
  public A223490() {
    this(false);
  }

  /**
   * Construct the stream of extreme factors.
   * @param largest true to select the largest rather than the smallest factor
   */
  protected A223490(final boolean largest) {
    mLargest = largest;
  }

  @Override
  public Z next() {
    final NavigableSet<Z> factors = FermiDirac.factors(Z.valueOf(++mN));
    return factors.isEmpty() ? Z.ONE : mLargest ? factors.last() : factors.first();
  }
}
