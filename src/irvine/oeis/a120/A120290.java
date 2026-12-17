package irvine.oeis.a120;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A120290 Numerator of generalized harmonic number H(p-1,2p)= Sum[ 1/k^(2p), {k,1,p-1}] divided by p^2 for prime p&gt;3.
 * @author Georg Fischer, Gregory Morse
 */
public class A120290 extends LambdaSequence {

  /** Construct the sequence. */
  public A120290() {
    super(3, n -> {
      final long p = Functions.PRIME.l(n);
      Q sum = Q.ZERO;
      for (long k = 1; k < p; ++k) {
        sum = sum.add(new Q(Z.ONE, Z.valueOf(k).pow(2 * p)));
      }
      return sum.num().divide(p).divide(p);
    });
  }
}
