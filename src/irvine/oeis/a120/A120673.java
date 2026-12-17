package irvine.oeis.a120;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A120673 Least number including digits 1,2,...,n and divisible by each of 1,2,...,n.
 * @author Georg Fischer
 */
public class A120673 extends FiniteSequence {

  protected A120673(final boolean distinct) {
    super(1, FINITE, new Z[0]);
    long step = 1;
    long k = 1;
    int mask = 0;
    for (int n = 1; n <= 9; ++n) {
      mask |= 1 << n;
      step = Functions.LCM.l(step, n);
      // The constraints are nested, so start at the previous minimum rounded up.
      k = (k + step - 1) / step * step;
      while ((Functions.SYNDROME.i(k) & mask) != mask
        || (distinct && Functions.DISTINCT_DIGIT_COUNT.i(k) != Functions.DIGIT_LENGTH.i(k))) {
        k += step;
      }
      add(Z.valueOf(k));
    }
  }

  /** Construct the sequence. */
  public A120673() {
    this(false);
  }
}
