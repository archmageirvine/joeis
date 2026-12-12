package irvine.oeis.a336;

import irvine.math.z.Z;
import irvine.oeis.triangle.EgfExponentialArray;

/**
 * A336345 Square array T(n,k), n&gt;=0, k&gt;=0, read by antidiagonals, where column k is the expansion of e.g.f. exp(2 * (exp(x) - Sum_{j=0..k} x^j/j!)).
 * @author Gregory Morse
 */
public class A336345 extends EgfExponentialArray {

  /** Construct the sequence. */
  public A336345() {
    super(0, 0, 0, (n, k) -> n <= k ? Z.ZERO : Z.TWO);
  }
}
