package irvine.oeis.a348;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A348533 Generalized Josephus problem: Let T(m,k), k&gt;=2, m=1,2,3,.., be the number of people on a circle such that the survivor is one of the first k-1 people after every k-th person has been removed.
 * @author Gregory Morse
 */
public class A348533 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A348533() {
    super(1, 1, 2, 1);
  }

  @Override
  public Z matrixElement(final int m, final int k) {
    Z size = Z.ONE;
    Z survivor = Z.ONE;
    for (int j = 1; j < m; ++j) {
      final long p = size.mod(k - 1L);
      final long e = survivor.compareTo(Z.valueOf(p)) > 0 ? -p : k - 1L - p;
      size = size.multiply(k).add(e).divide(k - 1L);
      survivor = survivor.add(e - 1).mod(size).add(1);
    }
    return size;
  }
}
