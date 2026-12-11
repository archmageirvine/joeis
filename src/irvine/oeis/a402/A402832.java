package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.oeis.FilterNumberSequence;

/**
 * A402832 Numbers k such that PrimePi(k) divides Sum_{d|k} PrimePi(d), where PrimePi = A000720.
 * @author Sean A. Irvine
 */
public class A402832 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A402832() {
    super(1, 2, k -> Integers.SINGLETON.sumdiv(k, Functions.PRIME_PI::z).mod(Functions.PRIME_PI.z(k)).isZero());
  }
}
