package irvine.oeis.a137;

import irvine.math.z.Z;
import irvine.oeis.recur.BinomialBasisExpansion;

/**
 * A137159 G.f.: 1 = Sum_{n&gt;=0} a(n)*x^n/(1+x)^(8*2^n).
 * @author Gregory Morse
 */
public class A137159 extends BinomialBasisExpansion {

  /** Construct the sequence. */
  public A137159() {
    super(0, n -> Z.ONE.shiftLeft(n + 3), false, n -> n == 0);
  }
}
