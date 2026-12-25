package irvine.oeis.a386;

import irvine.math.z.Z;
import irvine.oeis.gf.ExponentialMomentSum;

/**
 * A386646 Expansion of e.g.f. Sum_{n&gt;=0} (2^n + x)^n * x^n / n!.
 * @author Gregory Morse
 */
public class A386646 extends ExponentialMomentSum {

  /** Construct the sequence. */
  public A386646() {
    super(0, 0, k -> k, k -> Z.ONE.shiftLeft(k),
      k -> 2, k -> Z.ONE.shiftLeft(k * k), true, false);
  }
}
