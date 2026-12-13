package irvine.oeis.a226;

import irvine.math.z.FibonacciWord;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A226207
 * @author Gregory Morse
 */
public class A226207 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A226207() {
    super(1, 1, 1, -1);
  }

  @Override
  public Z matrixElement(final int i, final int j) {
    return FibonacciWord.distance(Z.valueOf(i), Z.valueOf(j));
  }
}
