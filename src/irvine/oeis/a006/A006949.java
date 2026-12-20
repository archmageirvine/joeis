package irvine.oeis.a006;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A006949 A well-behaved cousin of the Hofstadter sequence: a(n) = a(n - 1 - a(n-1)) + a(n - 2 - a(n-2)) for n &gt; 2 with a(0) = a(1) = a(2) = 1.
 * @author Sean A. Irvine
 */
public class A006949 extends CachedSequence {

  /** Construct the sequence. */
  public A006949() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n < 3) {
      return Z.ONE;
    }
    return a(n - 1 - a(n - 1).intValueExact()).add(a(n - 2 - a(n - 2).intValueExact()));
  }
}
