package irvine.oeis.a212;

import irvine.math.MemoryFunction1;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a059.A059912;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A212737 Square array A(n,k), n&gt;=1, k&gt;=1, read by antidiagonals, where column k lists the orders of degree-d irreducible polynomials over GF(prime(k)); listing order for each column: ascending d, ascending value.
 * @author Gregory Morse
 */
public class A212737 extends UpperLeftTriangle {
  private final MemoryFunction1<MemorySequence> mColumns = new MemoryFunction1<>() {
    @Override
    protected MemorySequence compute(final int column) {
      return MemorySequence.cachedSequence(new A059912(1, Functions.PRIME.l(column)));
    }
  };

  /** Construct the sequence. */
  public A212737() {
    super(1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return mColumns.get(k).a(n - 1);
  }
}
