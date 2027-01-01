package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;

/**
 * A176843 The number of iterations of the map n -&gt; n - bigomega(phi(n)) until reaching 2.
 * @author Gregory Morse
 */
public class A176843 extends MemorySequence {

  /** Construct the sequence. */
  public A176843() {
    super(2, 0);
  }

  @Override
  protected Z computeNext() {
    final long n = size() + 2L;
    return a(n - Functions.BIG_OMEGA.l(Functions.PHI.z(n))).add(1);
  }
}
