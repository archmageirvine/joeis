package irvine.oeis.a205;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A205727 Number of odd semiprimes &lt;= n^2.
 * @author Gregory Morse
 */
public class A205727 extends Sequence1 {

  private final boolean mSquares;
  private long mN = 0;

  /** Construct the sequence. */
  public A205727() {
    this(true);
  }

  protected A205727(final boolean squares) {
    mSquares = squares;
  }

  @Override
  public Z next() {
    final Z square = Z.valueOf(++mN).square();
    Z count = Z.ZERO;
    for (long p = 3; p <= mN; p = Functions.NEXT_PRIME.l(p)) {
      count = count.add(Functions.PRIME_PI.z(square.divide(p)).subtract(Functions.PRIME_PI.z(mSquares ? p - 1 : p)));
    }
    return count;
  }
}
