package irvine.oeis.a335;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.cons.IrrationalBeattySequence;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A335500 2nd Lucas-Wythoff array (w(n,k)), by antidiagonals; see Comments.
 * @author Gregory Morse
 */
public class A335500 extends UpperLeftTriangle {

  protected final IrrationalBeattySequence mGolden = new IrrationalBeattySequence(1, CR.PHI);

  @Override
  public Z matrixElement(final int n, final int k) {
    return mGolden.a(n).multiply(Functions.LUCAS.z(k)).add(Functions.LUCAS.z(k - 1).multiply(n - 1));
  }

  /** Construct the sequence. */
  public A335500() {
    super(1);
  }
}
