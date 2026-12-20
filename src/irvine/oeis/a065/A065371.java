package irvine.oeis.a065;

import irvine.math.function.Functions;
import irvine.oeis.MultiplicativeSequence;

/**
 * A065371 a(1) = 1, a(prime(i)) = prime(i) - i for i &gt; 0 and a(u * v) = a(u) * a(v) for u, v &gt; 0.
 * @author Sean A. Irvine
 */
public class A065371 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A065371() {
    super(1, (p, e) -> p.subtract(Functions.PRIME_PI.z(p)).pow(e));
  }
}
