package irvine.oeis.a329;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A329402 Number of rectangles (w X h, w &lt;= h) with integer side lengths w and h having area = n * perimeter.
 * @author Gregory Morse
 */
public class A329402 extends LambdaSequence {

  /** Construct the sequence. */
  public A329402() {
    super(1, n -> new Q(Functions.SIGMA.z(0, Z.valueOf(n).square().multiply(4)), 2).ceiling());
  }
}
