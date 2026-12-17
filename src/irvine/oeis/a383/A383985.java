package irvine.oeis.a383;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.Stirling2TransformSequence;

/**
 * A383985 Series expansion of the exponential generating function LambertW(1-exp(x)), see A000169.
 * @author Sean A. Irvine
 */
public class A383985 extends Stirling2TransformSequence {

  /** Construct the sequence. */
  public A383985() {
    super(new LambdaSequence(1, n -> Z.valueOf(-n).pow(n - 1)).prepend(0), 0);
  }
}
