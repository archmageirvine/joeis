package irvine.oeis.a055;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A055748 A chaotic cousin of the Hofstadter-Conway sequence A004001.
 * @author Sean A. Irvine
 */
public class A055748 extends CachedSequence {

  /** Construct the sequence. */
  public A055748() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    return n <= 2 ? Z.ONE : a(a(n - 1)).add(a(n - 1 - a(n - 2).intValueExact()));
  }
}
