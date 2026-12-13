package irvine.oeis.a353;

import irvine.factor.util.FactorUtils;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A353745 Number of runs in the ordered prime signature of n.
 * @author Gregory Morse
 */
public class A353745 extends LambdaSequence {

  private static Z runs(final long n) {
    int prev = 0;
    int count = 0;
    for (final int e : FactorUtils.primeSignature(Z.valueOf(n))) {
      if (e != prev) {
        ++count;
        prev = e;
      }
    }
    return Z.valueOf(count);
  }

  /** Construct the sequence. */
  public A353745() {
    super(1, A353745::runs);
  }
}
