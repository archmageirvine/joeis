package irvine.oeis.a321;

import irvine.factor.factor.Jaguar;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A321877 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals, where column k is the expansion of Product_{j&gt;=1} (1 + x^j)^sigma_k(j).
 * @author Gregory Morse
 */
public class A321877 extends EulerProductArray {

  /** Construct the sequence. */
  public A321877() {
    super(0, (k, j, r) -> Jaguar.factor(j).sigma(k).multiply((r & 1) == 0 ? -1 : 1));
  }
}
