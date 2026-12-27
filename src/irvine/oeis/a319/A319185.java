package irvine.oeis.a319;

import irvine.oeis.a000.A000384;
import irvine.oeis.recur.ConsecutiveSumValues;

/**
 * A319185 Numbers that are sums of consecutive hexagonal numbers (A000384).
 * @author Gregory Morse
 */
public class A319185 extends ConsecutiveSumValues {

  /** Construct the sequence. */
  public A319185() {
    super(1, new A000384(), 1, k -> k > 0);
  }
}
