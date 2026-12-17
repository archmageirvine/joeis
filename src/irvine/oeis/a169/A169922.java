package irvine.oeis.a169;

import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A169922 Values of n &gt;= 0 such that 3*n-36+360/(n+10) is an integer.
 * @author Georg Fischer
 */
public class A169922 extends FiniteSequence {

  protected A169922(final int numerator, final int minimum, final IntUnaryOperator term) {
    super(1, FINITE, new Z[0]);
    for (int d = minimum; d <= numerator; ++d) {
      if (numerator % d == 0) {
        add(Z.valueOf(term.applyAsInt(d)));
      }
    }
  }

  /** Construct the sequence. */
  public A169922() {
    this(360, 10, d -> d - 10);
  }
}
