package irvine.oeis.a158;

import irvine.math.function.Functions;
import irvine.oeis.triangle.IterationTransformTriangle;

/**
 * A158835 Triangle, read by rows, that transforms diagonals in the array A158825 of coefficients of successive iterations of x*C(x) where C(x) is the Catalan function (A000108).
 * iterations of x*C(x) where C(x) is the Catalan function (A000108).
 * @author Gregory Morse
 */
public class A158835 extends IterationTransformTriangle {

  /** Construct the sequence. */
  public A158835() {
    super(1, Mode.DIAGONAL_SHIFT, k -> Functions.CATALAN.z(k));
  }
}
