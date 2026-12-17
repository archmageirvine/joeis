package irvine.oeis;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.SignedWindowSum.Score;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * Signed-window counts by number of windows and largest letter.
 * @author Gregory Morse
 */
public class SignedWindowTable extends AntidiagonalSequence {

  /**
   * Construct the table.
   * @param score window score
   */
  public SignedWindowTable(final Score score) {
    super(1, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        return new SignedWindowJoin(n, score).count(n, k);
      }
    });
  }
}
