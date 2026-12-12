package irvine.oeis.a324;

import irvine.math.function.Functions;
import irvine.oeis.transform.SingleTransformSequence;

/**
 * A324179 Number of distinct values A297167 obtains over divisors &gt; 1 of n, minus number of prime factors of n counted with multiplicity: a(n) = A324190(n) - A001222(n).
 * @author Gregory Morse
 */
public class A324179 extends SingleTransformSequence {

  /** Construct the sequence. */
  public A324179() {
    super(1, (k, n) -> k.subtract(Functions.BIG_OMEGA.z(n)), new A324190());
  }
}
