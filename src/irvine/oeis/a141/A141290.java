package irvine.oeis.a141;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A141290 Triangle read by rows, descending antidiagonals of a (1, 3, 5, ...) * (1, 4, 16, ...) multiplication table.
 * @author Gregory Morse
 */
public class A141290 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A141290() {
    super(1, 1, 1, -1, (n, k) -> Z.valueOf(2L * k - 1).shiftLeft(2L * (n - 1)));
  }
}
