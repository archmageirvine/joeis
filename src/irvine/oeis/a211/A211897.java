package irvine.oeis.a211;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A211897 G.f.: exp( Sum_{n&gt;=1} (2^n + (-1)^n)^n * x^n/n ).
 * @author Gregory Morse
 */
public class A211897 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A211897() {
    super(new LambdaSequence(1, k -> Z.ONE.shiftLeft(k).add((k & 1) == 0 ? 1 : -1).pow(k)));
  }
}
