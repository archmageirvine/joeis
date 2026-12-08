package irvine.oeis.a166;

import irvine.math.z.Z;
import irvine.oeis.triangle.IterationTransformTriangle;

/**
 * A166900 Triangle, read by rows, that transforms rows into diagonals in the table of coefficients of successive iterations of x+x^2 (cf. A122888).
 * iterations of x+x^2 (cf. A122888).
 * @author Gregory Morse
 */
public class A166900 extends IterationTransformTriangle {

  /** Construct the sequence. */
  public A166900() {
    super(0, Mode.ROW_TO_DIAGONAL, k -> k == 1 ? Z.ONE : Z.ZERO);
  }
}
