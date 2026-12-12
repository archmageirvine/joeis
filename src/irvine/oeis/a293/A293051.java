package irvine.oeis.a293;

import irvine.math.z.Z;
import irvine.oeis.triangle.EgfExponentialArray;

/**
 * A293051 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals, where column k is the expansion of e.g.f. exp(Sum_{i=0..k} x^i/i! - exp(x)).
 * @author Gregory Morse
 */
public class A293051 extends EgfExponentialArray {

  /** Construct the sequence. */
  public A293051() {
    super(0, 0, 0, (n, k) -> n <= k ? Z.ZERO : Z.NEG_ONE);
  }
}
