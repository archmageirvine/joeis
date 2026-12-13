package irvine.oeis.a391;

import java.util.HashMap;
import java.util.Map;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.CarrylessQuotients;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A391725 Square array read by descending antidiagonals: A(n, k) is the k-th odd number i that satisfies i*n = A048720(i,m) for some m, where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A391725 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A391725() {
    this(2, true, false);
  }

  /**
   * Choose the multiplier stream and whether to return the quotient.
   * @param step 1 for all positive integers, or 2 for odd integers
   * @param polynomialDivision whether division, rather than multiplication, is carryless
   * @param quotient whether to return the quotient instead of the multiplier
   */
  protected A391725(final int step, final boolean polynomialDivision, final boolean quotient) {
    super(1, new MemoryFunctionInt2<Z>() {
      private final Map<Integer, CarrylessQuotients.Row> mRows = new HashMap<>();

      @Override
      protected Z compute(final int n, final int k) {
        return mRows.computeIfAbsent(n, r -> new CarrylessQuotients.Row(Z.valueOf(r), step, polynomialDivision)).term(k, quotient);
      }
    });
  }
}
