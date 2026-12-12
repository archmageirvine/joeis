package irvine.oeis.a380;

import irvine.math.group.TotientPreimages;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A380594 a(n) is the number of positive integers having 2*n primitive roots.
 * @author Gregory Morse
 */
public class A380594 extends LambdaSequence {

  /** Construct the sequence. */
  public A380594() {
    super(1, n -> Z.valueOf(TotientPreimages.withGeneratorCount(Z.valueOf(n).multiply2()).size()));
  }
}
