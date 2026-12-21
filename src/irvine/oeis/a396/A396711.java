package irvine.oeis.a396;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LagrangeIterationArray;

/**
 * A396711 Square array A(n,k), n&gt;=1, k&gt;=0, read by antidiagonals downwards, where A(n,k) = n! * [x^n] -W_k(-x)/(1 + W_k(-x)) and W_k(x) is the k-th iterate of LambertW(x).
 * @author Gregory Morse
 */
public class A396711 extends LagrangeIterationArray {

  /** Construct the sequence. */
  public A396711() {
    super(1, 1, 1, 0, true, n -> Functions.FACTORIAL.z(n));
  }
}
