package irvine.oeis.a292;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A292218 The n-th iteration of (k -&gt; k + sum of base-100 digits of k) applied to n.
 * @author Gregory Morse
 */
public class A292218 extends LambdaSequence {

  /** Construct the sequence. */
  public A292218() {
    super(1, n -> {
      Z k = Z.valueOf(n);
      for (long j = 0; j < n; ++j) {
        k = k.add(Functions.DIGIT_SUM.z(100, k));
      }
      return k;
    });
  }
}
