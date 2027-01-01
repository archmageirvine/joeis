package irvine.oeis.a319;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A319259 Minimal number of straight lines of a covering tree needed to cover n X n X n points arranged in a 3-D grid.
 * @author Georg Fischer
 */
public class A319259 extends LambdaSequence {

  /** Construct the sequence. */
  public A319259() {
    super(1, n -> {
      if (n > 3 && (n & 1) != 0) {
        throw new UnsupportedOperationException("The minimum is unknown for odd n >= 5");
      }
      return Z.valueOf(n).square().add(n);
    }, 1, 4);
  }
}
