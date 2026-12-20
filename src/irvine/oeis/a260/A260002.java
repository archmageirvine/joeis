package irvine.oeis.a260;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A260002 Sudan Numbers: a(n)= f(n,n,n) where f is the Sudan function.
 * @author Georg Fischer
 */
public class A260002 extends LambdaSequence {

  private static Z sudan(final long rank, final Z x, final Z y) {
    if (rank == 0) {
      return x.add(y);
    }
    if (rank == 1) {
      return x.add(2).shiftLeft(y.longValueExact()).subtract(y).subtract(2);
    }
    Z t = x;
    for (long k = 1; k <= y.longValueExact(); ++k) {
      t = sudan(rank - 1, t, t.add(k));
    }
    return t;
  }

  /** Construct the sequence. */
  public A260002() {
    super(0, n -> sudan(n, Z.valueOf(n), Z.valueOf(n)));
  }
}
