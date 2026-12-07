package irvine.oeis.a376;

import irvine.factor.util.DedekindPsiPreimage;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A376212 a(n) is the least k such that A001615(k) = 2*n, or -1 if there is no such k, where A001615 is the Dedekind psi function.
 * Dedekind psi function.
 * @author Gregory Morse
 */
public class A376212 extends LambdaSequence {

  /** Construct the sequence. */
  public A376212() {
    super(1, n -> DedekindPsiPreimage.least(Z.valueOf(n).multiply2()));
  }
}
