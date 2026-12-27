package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A376131 Total number of times all nodes fire in a chip-firing game starting with 2n chips at the root on an infinite binary tree with a loop at the root.
 * @author Gregory Morse
 */
public class A376131 extends LambdaSequence {

  protected A376131(final int arity, final boolean rootOnly) {
    super(1, n -> {
      // The stable chip counts by level are the bijective base-arity digits
      // of arity*n. The units digit is arity, leaving n-1 for the other levels.
      long v = n - 1;
      Z sum = Z.ZERO;
      Z weight = Z.ZERO;
      Z power = Z.ONE;
      for (int level = 1; v > 0; ++level) {
        --v;
        weight = weight.add(power.multiply(rootOnly ? 1 : level));
        sum = sum.add(weight.multiply(v % arity + 1));
        power = power.multiply(arity);
        v /= arity;
      }
      return sum;
    });
  }

  /** Construct the sequence. */
  public A376131() {
    this(2, false);
  }
}
