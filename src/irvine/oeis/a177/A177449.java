package irvine.oeis.a177;

import irvine.math.z.Z;
import irvine.oeis.recur.BinomialBasisExpansion;

/**
 * A177449 G.f.: Sum_{n&gt;=0} a(n)*x^n/(1+x)^(3*n^2) = 1+x.
 * @author Gregory Morse
 */
public class A177449 extends BinomialBasisExpansion {

  /** Construct the sequence. */
  public A177449() {
    super(0, n -> Z.valueOf(3L * n * n), false, n -> n <= 1);
  }
}
