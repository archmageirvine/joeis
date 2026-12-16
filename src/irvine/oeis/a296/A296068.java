package irvine.oeis.a296;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A296068 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals, where column k is the expansion of Product_{j&gt;=1} ((1 + x^(2*j))/(1 - x^(2*j-1)))^k.
 * @author Gregory Morse
 */
public class A296068 extends EulerProductArray {

  /** Construct the sequence. */
  public A296068() {
    super(0, (k, j, r) -> Z.valueOf((j & 1) == 0 && (r & 1) == 0 ? -k : k));
  }
}
