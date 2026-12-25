package irvine.oeis.a192;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A192000 Sum of binomial numbers A000332(k+3), with k in the reduced residue system modulo n.
 * @author Gregory Morse
 */
public class A192000 extends LambdaSequence {

  /** Construct the sequence. */
  public A192000() {
    super(1, n -> Integers.SINGLETON.sum(0, n - 1,
      k -> Z.valueOf(n).gcd(Z.valueOf(k)).isOne() ? Binomial.binomial(k + 3, 4) : Z.ZERO));
  }
}
