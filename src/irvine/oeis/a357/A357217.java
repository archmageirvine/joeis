package irvine.oeis.a357;

import irvine.math.Josephus;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;
import irvine.util.Permutation;

/**
 * A357217
 * @author Gregory Morse
 */
public class A357217 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A357217() {
    super(1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return Z.valueOf(Permutation.countCycles(Josephus.permutation(n, j -> k)));
  }
}
