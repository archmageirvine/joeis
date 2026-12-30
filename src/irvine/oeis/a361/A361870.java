package irvine.oeis.a361;

import irvine.math.group.SymmetricGroup;
import irvine.math.polynomial.CycleIndex;
import irvine.math.polynomial.MultivariateMonomial;
import irvine.math.polynomial.WreathExponentiation;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A361870 Array read by downward antidiagonals: A(n,k) is the number of nonequivalent 2-colorings of the cells of an n-dimensional hypercube with edges k cells long under action of symmetry.
 * @author Gregory Morse
 */
public class A361870 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A361870() {
    super(0, 0, 0, -1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    if (n == 0 || k < 2) {
      return n == 0 || k == 1 ? Z.TWO : Z.ONE;
    }
    final CycleIndex flips = new CycleIndex();
    flips.add(MultivariateMonomial.create(1, k, Q.HALF));
    final MultivariateMonomial reflection = MultivariateMonomial.create(2, k / 2, Q.HALF);
    reflection.add(1, k & 1);
    flips.add(reflection);
    return WreathExponentiation.exponentiation(flips, SymmetricGroup.create(n).cycleIndex()).apply(1).toZ();
  }
}
