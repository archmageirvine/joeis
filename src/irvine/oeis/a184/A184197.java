package irvine.oeis.a184;

import irvine.math.z.Z;
import irvine.oeis.BlockConstraintArray;

/**
 * A184197 T(n,k)=Half the number of (n+1)X(k+1) binary arrays with no 2X2 subblock containing exactly one 1.
 * @author Gregory Morse
 */
public class A184197 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A184197() {
    super(1, 2, 2, 2, Rule.SUM, false, true, 0, 2, 3, 4);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final Z count = super.matrixElement(n, k);
    if (count.isOdd()) {
      throw new ArithmeticException();
    }
    return count.divide2();
  }
}
