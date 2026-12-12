package irvine.oeis.a324;

import irvine.math.function.Functions;
import irvine.oeis.transform.SingleTransformSequence;

/**
 * A324192 Number of distinct values A297167 obtains over divisors &gt; 1 of n, minus number of distinct prime factors of n: a(n) = A324190(n) - A001221(n).
 * @author Gregory Morse
 */
public class A324192 extends SingleTransformSequence {

  /** Construct the sequence. */
  public A324192() {
    super(1, (k, n) -> k.subtract(Functions.OMEGA.z(n)), new A324190());
  }
}
