package irvine.oeis.a260;

import irvine.math.function.Functions;
import irvine.oeis.a173.A173426;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A260587 Number of distinct prime factors of A173426(n) = concatenation of (1, 2, ..., n, n-1, ..., 1).
 * @author Gregory Morse
 */
public class A260587 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A260587() {
    super(1, new A173426(), v -> Functions.OMEGA.z(v));
  }
}
