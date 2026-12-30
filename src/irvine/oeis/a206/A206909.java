package irvine.oeis.a206;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A206909 Position of 2n+cos(n) when the sets {2k+cos(k)} and {2k+sin(k)} are jointly ranked.
 * @author Gregory Morse
 */
public class A206909 extends LambdaSequence {

  /** Construct the sequence. */
  public A206909() {
    super(1, n -> Z.valueOf(n).multiply2().subtract(CR.valueOf(n).cos().compareTo(CR.valueOf(n).sin()) < 0 ? 1 : 0));
  }
}
