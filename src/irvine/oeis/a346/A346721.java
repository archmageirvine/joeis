package irvine.oeis.a346;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.lattice.EisensteinSpiral;
import irvine.math.lattice.EisensteinSpiral.Point;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A346721 Use the cells of a hexagonal grid to represent the algebraic integers in the integer ring of Q(sqrt(-7)), as explained in the comments. Number the cells along the counterclockwise hexagonal spiral that starts with cells 0 and 1 representing integers 0 and 1. List the cells that represent 0 or a prime in the ring.
 * @author Gregory Morse
 */
public class A346721 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final int mDiscriminant;
  private long mN = -1;

  protected A346721(final int discriminant) {
    mDiscriminant = discriminant;
  }

  /** Construct the sequence. */
  public A346721() {
    this(-7);
  }

  @Override
  public Z next() {
    if (mN < 0) {
      return Z.valueOf(++mN);
    }
    while (true) {
      final Point p = EisensteinSpiral.point(++mN);
      final long b = p.y();
      final long a = p.x() - b;
      if (b == 0) {
        final long q = Math.abs(a);
        if (mPrime.isPrime(q) && Functions.KRONECKER.i(mDiscriminant, q) == -1) {
          return Z.valueOf(mN);
        }
      } else {
        // A nonrational element is prime exactly when it has rational prime norm.
        final Z norm = Z.valueOf(a).square().add(Z.valueOf(a).multiply(b))
          .add(Z.valueOf(b).square().multiply((1 - mDiscriminant) / 4));
        if (mPrime.isPrime(norm)) {
          return Z.valueOf(mN);
        }
      }
    }
  }
}
