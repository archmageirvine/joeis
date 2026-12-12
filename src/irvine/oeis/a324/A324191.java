package irvine.oeis.a324;

import irvine.oeis.a000.A000005;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A324191 Number of divisors of n minus the number of distinct values that A297167 obtains over the divisors &gt; 1 of n: a(n) = A000005(n) - A324190(n).
 * @author Gregory Morse
 */
public class A324191 extends PairTransformSequence {

  /** Construct the sequence. */
  public A324191() {
    super(1, new A000005(), new A324190(), (n, u, v) -> u.subtract(v));
  }
}
