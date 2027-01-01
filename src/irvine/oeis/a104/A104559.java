package irvine.oeis.a104;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A104559 Triangle, read by rows, of the number of left factors of peakless Motzkin paths of length n having k number of U's and D's (i.e., number of paths from (0,0) to the line x=n, consisting of steps U=(1,1), H=(1,0), D=(1,-1), that never go below the x-axis and a U step is never followed by a D step).
 * @author Gregory Morse
 */
public class A104559 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    final int i = k / 2;
    final int j = k - i;
    return Binomial.binomial(n - i, j).multiply(Binomial.binomial(n - j, i));
  }
}
