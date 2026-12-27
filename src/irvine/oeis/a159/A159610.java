package irvine.oeis.a159;

import irvine.math.z.Z;
import irvine.oeis.a000.A000166;
import irvine.oeis.a000.A000255;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.Triangle;

/**
 * A159610 Triangle read by rows: row n consists of n copies of A000255(n+1) followed by A000166(n+2).
 * @author Gregory Morse
 */
public class A159610 extends Triangle {

  private final MemorySequence mD = MemorySequence.cachedSequence(new A000166());
  private final MemorySequence mM = MemorySequence.cachedSequence(new A000255());

  @Override
  public Z compute(final int n, final int k) {
    return k == n ? mD.a(n + 2) : mM.a(n + 1);
  }
}
