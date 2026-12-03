package irvine.oeis.a333;

import irvine.math.z.Z;
import irvine.oeis.a052.A052126;
import irvine.oeis.memory.MemorySequence;

/**
 * A333794 a(1) = 1, for n &gt; 1, a(n) = n + a(n-A052126(n)).
 * @author Gregory Morse
 */
public class A333794 extends MemorySequence {

  private final A052126 mDivisors = new A052126();

  /** Construct the sequence. */
  public A333794() {
    super(1);
  }

  @Override
  protected Z computeNext() {
    final int n = size() + 1;
    final int divisor = mDivisors.next().intValueExact();
    if (n == 1) {
      return Z.ONE;
    }
    return a(n - divisor).add(n);
  }
}
