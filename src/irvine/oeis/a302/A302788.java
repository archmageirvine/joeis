package irvine.oeis.a302;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a223.A223490;

/**
 * A302788 Number of times the smallest Fermi-Dirac factor of n is the smallest Fermi-Dirac factor for numbers &lt;= n; a(1) = 1.
 * @author Gregory Morse
 */
public class A302788 extends Sequence1 {

  private final Sequence mFactors;
  private final Map<Z, Z> mCounts = new HashMap<>();

  /** Construct the sequence. */
  public A302788() {
    this(new A223490());
  }

  /**
   * Construct the running occurrence counts for a stream of factors.
   * @param factors underlying sequence
   */
  protected A302788(final Sequence factors) {
    mFactors = factors;
  }

  @Override
  public Z next() {
    return mCounts.merge(mFactors.next(), Z.ONE, Z::add);
  }
}
