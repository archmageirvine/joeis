package irvine.oeis.a193;

import java.util.Set;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a031.A031177;

/**
 * A193565 Unhappy numbers which enter the cycle (4, 16, 37, 58, 89, 145, 42, 20) at 4.
 * @author Gregory Morse
 */
public class A193565 extends FilterSequence {

  private static final Set<Long> CYCLE = Set.of(4L, 16L, 37L, 58L, 89L, 145L, 42L, 20L);

  private static long entry(final long n) {
    long m = n;
    while (!CYCLE.contains(m)) {
      m = Functions.DIGIT_SUM_SQUARES.l(m);
    }
    return m;
  }

  protected A193565(final long target) {
    super(1, new A031177(), n -> entry(n.longValueExact()) == target);
  }

  /** Construct the sequence. */
  public A193565() {
    this(4);
  }
}
