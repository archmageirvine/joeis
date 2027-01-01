package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000290;

/**
 * A193003 Squares k such that gcd(sigma(k),usigma(k)) &gt; 1, where usigma is A034448.
 * @author Gregory Morse
 */
public class A193003 extends FilterSequence {

  /** Construct the sequence. */
  public A193003() {
    super(1, new A000290().skip(), k -> !Functions.SIGMA1.z(k).gcd(Functions.USIGMA1.z(k)).equals(Z.ONE));
  }
}
