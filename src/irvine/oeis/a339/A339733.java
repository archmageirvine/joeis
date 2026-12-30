package irvine.oeis.a339;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A339733 Square array T(n, k) read by antidiagonals, n &gt; 0 and k &gt; 0; let G be the undirected graph with nodes {g_k, k &gt; 0} such that for any k &gt; 0, g_k is connected to g_{k+1} and g_{A064413(k)} is connected to g_{A064413(k+1)}; T(n, k) is the distance between g_n and g_k.
 * @author Gregory Morse
 */
public class A339733 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A339733() {
    super(1, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        return n > k ? get(k, n) : new A339731.Search(n).distance(k);
      }
    });
  }
}
