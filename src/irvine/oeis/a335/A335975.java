package irvine.oeis.a335;

import irvine.math.z.Z;
import irvine.oeis.triangle.EgfExponentialArray;

/**
 * A335975 Square array T(n,k), n&gt;=0, k&gt;=0, read by antidiagonals downwards, where column k is the expansion of e.g.f. exp(k*(exp(x) - 1) + x).
 * @author Gregory Morse
 */
public class A335975 extends EgfExponentialArray {

  /** Construct the sequence. */
  public A335975() {
    super(0, 0, 0, (n, k) -> Z.valueOf(k + (n == 1 ? 1L : 0L)));
  }
}
