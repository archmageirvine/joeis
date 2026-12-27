package irvine.oeis.a297;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A297492 a(n) = (1/2) * Sum_{|k|&lt;=2*sqrt(p)} k^6*H(4*p-k^2) where H() is the Hurwitz class number and p is the n-th prime.
 * @author Gregory Morse
 */
public class A297492 extends LambdaSequence {

  /** Construct the sequence. */
  public A297492() {
    super(1, n ->
      Functions.PRIME.z(n).pow(4).multiply(5).subtract(Functions.PRIME.z(n).square().multiply(9))
        .subtract(Functions.PRIME.z(n).multiply(5)).subtract(1));
  }
}
