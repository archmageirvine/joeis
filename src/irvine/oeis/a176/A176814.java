package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;

/**
 * A176814 The number of iterations needed to reach 1 under the map n-&gt; n-bigomega(n).
 * @author Gregory Morse
 */
public class A176814 extends MemorySequence {

  /** Construct the sequence. */
  public A176814() {
    super(1, 0);
  }

  @Override
  protected Z computeNext() {
    final long n = size() + 1L;
    return a(n - Functions.BIG_OMEGA.l(n)).add(1);
  }
}
