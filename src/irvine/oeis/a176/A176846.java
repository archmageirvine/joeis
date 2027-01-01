package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;

/**
 * A176846 Number of iterations of the map n-&gt; n - sigma(bigomega(n)) needed to reach 1.
 * @author Gregory Morse
 */
public class A176846 extends MemorySequence {

  /** Construct the sequence. */
  public A176846() {
    super(1, 0);
  }

  @Override
  protected Z computeNext() {
    final long n = size() + 1L;
    return a(n - Functions.SIGMA.l(Functions.BIG_OMEGA.l(n))).add(1);
  }
}
