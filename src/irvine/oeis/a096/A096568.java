package irvine.oeis.a096;

import java.util.function.Function;

import irvine.math.z.Z;
import irvine.oeis.a003.A003242;
import irvine.oeis.triangle.Triangle;

/**
 * A096568 By rows, array T(n,k)=number of compositions of n with first part k and no equal adjacent parts.
 * @author Gregory Morse
 */
public class A096568 extends Triangle {

  private final A003242 mCounts = new A003242();

  /** Construct the sequence. */
  public A096568() {
    setOffset(1);
    hasRAM(true);
  }

  static Function<Long, Z> column(final int part) {
    final A096568 triangle = new A096568();
    return n -> triangle.get(Math.toIntExact(n) - 1, part - 1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    // Remove the initial k+1: the rest must not start with the same part.
    return mCounts.get((long) n - k, k + 1L);
  }
}
