package irvine.oeis.a124;

import irvine.math.z.Z;
import irvine.oeis.recur.BinomialKernelSequence;

/**
 * A124453 Define Tuba numbers T(k,d,b) (0 &lt;= d &lt; b) by Sum_{j=0..k} binomial(k,j)*floor((k+d)/b)^(k-j)*T(j,d,b) = delta(k,0). Sequence gives T(n,0,2).
 * @author Gregory Morse
 */
public class A124453 extends BinomialKernelSequence {

  /** Construct the sequence. */
  public A124453() {
    super((n, k) -> n, (n, k) -> k, (n, k) -> Z.valueOf(n / 2).pow(k).negate());
  }
}
