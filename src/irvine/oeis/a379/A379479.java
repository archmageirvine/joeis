package irvine.oeis.a379;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a003.A003961;

/**
 * A379479 Numbers k such that the greatest common divisor of k, sigma(k) and A003961(k) is 1 and gcd(A003961(k)-2k, A003961(k)-sigma(k)) &gt; 1.
 * @author Gregory Morse
 */
public class A379479 extends FilterSequence {

  /** Construct the sequence. */
  public A379479() {
    super(1, new A379477(), n -> n.gcd(Functions.SIGMA1.z(n)).gcd(new A003961().a(n)).isOne());
  }
}
