package irvine.oeis.a320;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A320570 a(n) = L_n(n), where L_n(x) is the Lucas polynomial.
 * @author Gregory Morse
 */
public class A320570 extends LambdaSequence {

  /** Construct the sequence. */
  public A320570() {
    super(0, n -> {
      Z a = Z.TWO;
      Z b = Z.valueOf(n);
      for (long k = 0; k < n; ++k) {
        final Z t = b.multiply(n).add(a);
        a = b;
        b = t;
      }
      return a;
    });
  }
}
