package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.gf.ExponentialMomentSum;

/**
 * A357539 a(n) = coefficient of x^n/n! in: Sum_{n&gt;=0} ( x*exp(x) )^(n*(n+1)/2).
 * @author Gregory Morse
 */
public class A357539 extends ExponentialMomentSum {

  /** Construct the sequence. */
  public A357539() {
    super(0, 0, k -> k * (k + 1) / 2, k -> Z.valueOf(k).multiply(k + 1).divide2(),
      k -> 1, k -> Z.ONE, false, false);
  }
}
