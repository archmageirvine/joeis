package irvine.oeis.a401;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.DistinctRoots;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence3;
import irvine.oeis.a003.A003849;

/**
 * A401899 Number of distinct eigenvalues of the Laplacian of the weighted n-cycle whose i-th edge has weight 1 or 2 according as the i-th term of the Fibonacci word A003849 is 0 or 1.
 * @author Sean A. Irvine
 */
public class A401899 extends Sequence3 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final Sequence mWord = new A003849();
  private Z mProduct = Z.ONE;
  private Polynomial<Z> mA = RING.one();
  private Polynomial<Z> mB = RING.zero();
  private Polynomial<Z> mC = RING.zero();
  private Polynomial<Z> mD = RING.one();

  /** Construct the sequence. */
  public A401899() {
    step();
    step();
  }

  private void step() {
    // Transfer (v_i, w_{i-1}(v_i-v_{i-1})) to the next vertex,
    // clearing a denominator w from the transfer matrix.
    final Z w = mWord.next().add(1);
    mProduct = mProduct.multiply(w);
    final Polynomial<Z> c = RING.subtract(mC, mA.shift(1));
    final Polynomial<Z> d = RING.subtract(mD, mB.shift(1));
    mA = RING.add(RING.multiply(mA, w), c);
    mB = RING.add(RING.multiply(mB, w), d);
    mC = RING.multiply(c, w);
    mD = RING.multiply(d, w);
  }

  @Override
  public Z next() {
    step();
    // Before clearing denominators the product has determinant 1,
    // so the periodic boundary condition is precisely trace = 2.
    final Polynomial<Z> cp = RING.subtract(RING.add(mA, mD), RING.monomial(mProduct.multiply2(), 0));
    return Z.valueOf(DistinctRoots.count(RING.abs(cp)));
  }
}
