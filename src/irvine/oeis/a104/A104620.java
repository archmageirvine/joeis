package irvine.oeis.a104;

import irvine.math.z.Z;
import irvine.oeis.base.NaturalNumberDigitDiagonal;
import irvine.oeis.triangle.LambdaTable;

/**
 * A104620 Consider the presentation of the digits of the natural numbers in a triangular form for successive bases, b. Now examine the main diagonal of these triangles and note the first occurrence of the n digits (0 through b-1). This is its own triangle presented here.
 * @author Gregory Morse
 */
public class A104620 extends LambdaTable {

  /** Construct the sequence. */
  public A104620() {
    super(1, 1, b -> new Integer[] {0, b - 1}, (b, d) -> b == 1 ? Z.ONE : NaturalNumberDigitDiagonal.firstPosition(b, d));
  }
}
