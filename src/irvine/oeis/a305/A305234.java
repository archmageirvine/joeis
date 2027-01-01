package irvine.oeis.a305;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A305234 Number of successors of n having the same value of A001221 as n.
 * @author Gregory Morse
 */
public class A305234 extends LambdaSequence {

  /** Construct the sequence. */
  public A305234() {
    super(1, n -> {
      final int w = Functions.OMEGA.i(n);
      long k = n + 1;
      while (Functions.OMEGA.i(k) == w) {
        ++k;
      }
      return Z.valueOf(k - n - 1);
    });
  }
}
