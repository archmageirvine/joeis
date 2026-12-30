package irvine.oeis.a378;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a376.A376865;

/**
 * A378233 a(1) = 1, a(2) = 2, let i = a(n-2), j = a(n-1). For n &gt; 2, If i*j is a term in A055932, a(n) is the least novel multiple of the smallest prime which does not divide i*j. Otherwise a(n) is the least novel multiple of the greatest prime &lt; Gpf(i*j) which does not divide i*j.
 * @author Gregory Morse
 */
public class A378233 extends A376865 {

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    final Z n = i.multiply(j);
    final Z g = Functions.GPF.z(n);
    final Z missing = firstMissingPrime(n);
    return multiple(missing.compareTo(g) > 0 ? missing : factor(n, g, missing));
  }
}
