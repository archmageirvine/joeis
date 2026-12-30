package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.TrianglePerimeterSum;
import irvine.oeis.a061.A061358;
import irvine.oeis.memory.MemorySequence;

/**
 * A334134 Number of integer-sided triangles with perimeter n whose side lengths can be written as the sum of two primes in the same number of ways.
 * @author Gregory Morse
 */
public class A334134 extends TrianglePerimeterSum {

  private final MemorySequence mWays = MemorySequence.cachedSequence(new A061358());

  @Override
  protected Z weight(final long a, final long b, final long c) {
    final Z t = mWays.a(Math.toIntExact(a));
    return t.equals(mWays.a(Math.toIntExact(b))) && t.equals(mWays.a(Math.toIntExact(c))) ? Z.ONE : Z.ZERO;
  }
}
