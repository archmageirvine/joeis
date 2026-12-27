package irvine.oeis.a307;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A307662 Triangle T(i,j=1..i) read by rows which contain the naturally ordered divisors-or-ones of the row number i.
 * @author Gregory Morse
 */
public class A307662 extends Triangle {

  /** Construct the sequence. */
  public A307662() {
    super(1);
  }

  @Override
  public Z compute(final int n, final int k) {
    return (n + 1) % (k + 1) == 0 ? Z.valueOf(k + 1) : Z.ONE;
  }
}
