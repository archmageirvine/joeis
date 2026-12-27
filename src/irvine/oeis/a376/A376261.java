package irvine.oeis.a376;

import irvine.oeis.a372.A372209;

/**
 * A376261 Products m of k = 5 consecutive primes p_1..p_k, where only p_1 &lt; m^(1/k).
 * @author Gregory Morse
 */
public class A376261 extends A372209 {

  /** Construct the sequence. */
  public A376261() {
    super(5, true);
  }
}
