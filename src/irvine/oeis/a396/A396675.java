package irvine.oeis.a396;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LagrangeIterationArray;

/**
 * A396675 Square array A(n,k), n&gt;=1, k&gt;=0, read by antidiagonals downwards, where A(n,k) = n! * [x^n] log(1 - W_k(-x)) and W_k(x) is the k-th iterate of LambertW(x).
 * @author Gregory Morse
 */
public class A396675 extends LagrangeIterationArray {

  /** Construct the sequence. */
  public A396675() {
    super(1, 1, 1, 0, true, n -> Functions.FACTORIAL.z(n - 1).multiply((n & 1) == 0 ? -1 : 1));
  }
}
