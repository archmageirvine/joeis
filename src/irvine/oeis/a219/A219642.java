package irvine.oeis.a219;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.memory.MemorySequence;

/**
 * A219642 Number of steps to reach 0 starting with n and using the iterated process: x -&gt; x - (number of 1's in Zeckendorf expansion of x).
 * @author Gregory Morse
 */
public class A219642 extends MemorySequence {

  @Override
  protected Z computeNext() {
    final int n = size();
    return n == 0 ? Z.ZERO : a(n - Zeckendorf.encode(Z.valueOf(n)).bitCount()).add(1);
  }
}
