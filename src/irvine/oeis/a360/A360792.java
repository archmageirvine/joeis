package irvine.oeis.a360;

import irvine.math.cr.CR;
import irvine.oeis.LambdaSequence;

/**
 * A360792 Integer portion of area of inscribed circle in a regular polygon having n sides of unit length.
 * @author Gregory Morse
 */
public class A360792 extends LambdaSequence {

  /** Construct the sequence. */
  public A360792() {
    super(3, n -> CR.PI.divide(CR.PI.divide(n).tan().square().multiply(4)).floor());
  }
}
