package irvine.oeis.a261;

import irvine.math.MemoryFunctionInt3;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.util.Pair;

/**
 * A261090 First differences of A261091: a(n) = A261091(n+1) - A261091(n).
 * @author Gregory Morse
 */
public class A261090 extends Sequence0 {

  private int mN = 0;
  private Z mPrevious = Z.ZERO;

  // Traverse a block of F(n) Zeckendorf suffixes downwards with a fixed
  // prefix of weight w. Return the step count and overshoot into the next block.
  private final MemoryFunctionInt3<Pair<Z, Integer>> mSteps = new MemoryFunctionInt3<>() {
    @Override
    protected Pair<Z, Integer> compute(final int n, final int w, final int skip) {
      if (n <= 2) {
        return skip == 0 ? new Pair<>(Z.ONE, w - 1) : new Pair<>(Z.ZERO, skip - 1);
      }
      // The upper block has leading digits 10, the lower one starts with 0.
      final Pair<Z, Integer> upper = get(n - 2, w + 1, skip);
      final Pair<Z, Integer> lower = get(n - 1, w, upper.right());
      return new Pair<>(upper.left().add(lower.left()), lower.right());
    }
  };

  @Override
  public Z next() {
    // The interval from F(n+1) to F(n+2)-1 has one fixed leading 1.
    final Z count = mSteps.get(++mN, 1, 0).left();
    final Z result = count.subtract(mPrevious);
    mPrevious = count;
    return result;
  }
}
