package irvine.oeis.a377;

import irvine.math.z.Z;
import irvine.oeis.a077.A077818;

/**
 * A377161 a(n) is the numerator of the probability that a self-avoiding random walk on the cubic lattice is trapped after n steps.
 * @author Gregory Morse
 */
public class A377161 extends A077818 {

  @Override
  public Z next() {
    return probability().num();
  }
}
