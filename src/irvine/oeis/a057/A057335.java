package irvine.oeis.a057;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A057335 a(0) = 1, and for n &gt; 0, a(n) = A000040(A000120(n)) * a(floor(n/2)); essentially sequence A055932 generated using A000120, hence sorted by number of factors.
 * @author Sean A. Irvine
 */
public class A057335 extends CachedSequence {

  /** Construct the sequence. */
  public A057335() {
    super(0);
  }

  @Override
  protected Z compute(final Z n) {
    return n.isZero() ? Z.ONE : Functions.PRIME.z(n.bitCount()).multiply(a(n.divide2()));
  }
}
