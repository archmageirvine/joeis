package irvine.oeis.a236;

import irvine.math.z.Z;
import irvine.oeis.triangle.IterationTransformTriangle;

/**
 * A236961 Triangle, read by rows, that transforms diagonals in the table of coefficients in the successive iterations of g.f. of A236960 such that column 0 equals T(n,0) = n^n.
 * iterations of g.f. of A236960 such that column 0 equals T(n,0) = n^n.
 * @author Gregory Morse
 */
public class A236961 extends IterationTransformTriangle {

  /** Construct the sequence. */
  public A236961() {
    super(0, k -> Z.valueOf(k).pow(k));
  }
}
