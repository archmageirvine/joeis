package irvine.oeis.a226;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A226726 Numbers n such that the product of its decimal digits (A007954) is between n/2-1 and n/2+1.
 * @author Georg Fischer, Gregory Morse
 */
public class A226726 extends FiniteSequence {

  /** Construct the sequence. */
  public A226726() {
    super(1, FINITE, new Z[0]);
    // With d digits the product divided by n is at most (9/10)^(d-1).
    for (int n = 1; n < 10000000; ++n) {
      int prod = 1;
      for (int k = n; k != 0; k /= 10) {
        prod *= k % 10;
      }
      if (Math.abs(n - 2 * prod) < 2) {
        add(Z.valueOf(n));
      }
    }
  }
}
