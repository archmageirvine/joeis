package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.a215.A215366;

/**
 * A305940 Irregular triangle where T(n,k) is the coefficient of s(y) in p(n), where s is Schur functions, p is power-sum symmetric functions, and y is the integer partition with Heinz number A215366(n,k).
 * @author Gregory Morse
 */
public class A305940 extends A215366 {

  /** Construct the sequence. */
  public A305940() {
    super(1);
  }

  @Override
  protected Z entry(final int n, final int[] p, final Z h) {
    // Only hooks contribute to the character of a full cycle.
    return p.length > 1 && p[1] > 1 ? Z.ZERO : Z.NEG_ONE.pow(p.length - 1);
  }
}
