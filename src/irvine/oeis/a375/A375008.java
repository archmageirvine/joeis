package irvine.oeis.a375;

import irvine.oeis.a372.A372209;

/**
 * A375008 Products m of k = 3 consecutive primes p_1..p_k, where only p_1 &lt; m^(1/k).
 * @author Gregory Morse
 */
public class A375008 extends A372209 {

  /** Construct the sequence. */
  public A375008() {
    super(3, true);
  }
}
