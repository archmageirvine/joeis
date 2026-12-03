package irvine.oeis.a332;

import irvine.factor.util.DedekindPsiPreimage;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A332042 Number of integers whose Dedekind psi function (A001615) values are n.
 * @author Gregory Morse
 */
public class A332042 extends LambdaSequence {

  /** Construct the sequence. */
  public A332042() {
    super(1, n -> DedekindPsiPreimage.count(Z.valueOf(n)));
  }
}
