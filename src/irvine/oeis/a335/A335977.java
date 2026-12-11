package irvine.oeis.a335;

import irvine.math.z.Z;
import irvine.oeis.triangle.EgfExponentialArray;

/**
 * A335977 Square array T(n,k), n&gt;=0, k&gt;=0, read by antidiagonals downwards, where column k is the expansion of e.g.f. exp(k*(1 - exp(x)) + x).
 * @author Gregory Morse
 */
public class A335977 extends EgfExponentialArray {

  /** Construct the sequence. */
  public A335977() {
    super(0, 0, 0, (n, k) -> Z.valueOf((n == 1 ? 1L : 0L) - k));
  }
}
