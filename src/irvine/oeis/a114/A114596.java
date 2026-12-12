package irvine.oeis.a114;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000957;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.Triangle;

/**
 * A114596 Triangle read by rows: T(n,k) is the number of hill-free Dyck paths of semilength n and having abscissa of first return equal to 2k (2&lt;=k&lt;=n). A hill in a Dyck path is a peak at level 1.
 * @author Gregory Morse
 */
public class A114596 extends Triangle {

  /** Construct the sequence. */
  public A114596() {
    super(2);
  }

  private final MemorySequence mFine = MemorySequence.cachedSequence(new A000957().skip());

  @Override
  protected Z compute(final int n, final int k) {
    return Functions.CATALAN.z(k + 1).multiply(mFine.a(n - k));
  }
}
