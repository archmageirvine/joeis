package irvine.oeis.a097;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a007.A007425;

/**
 * A097989 Numbers n such that n=tau_3(n)=A007425(n).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A097989 extends FiniteSequence {

  /** Construct the sequence. */
  public A097989() {
    super(1, FINITE, new Z[0]);
    // The local ratio binomial(e+2,2)/p^e is at most 3/2 for p=2, at
    // most 1 for p=3 and at most 3/5 for p>=5 and e>0. For p=2, e>=4
    // or p=3, e>=3 the total ratio is also <1. Hence n divides 8*9.
    final A007425 seq = new A007425();
    for (int n = 1; n <= 72; ++n) {
      if (72 % n == 0 && seq.a(n).equals(Z.valueOf(n))) {
        add(Z.valueOf(n));
      }
    }
  }
}
