package irvine.oeis.a400;

import irvine.math.group.ReducedTotientRange;
import irvine.math.z.Z;
import irvine.oeis.a396.A396684;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A400852 Number of k such that the multiplicative group of squares modulo k is cyclic of order A396684(n).
 * @author Gregory Morse
 */
public class A400852 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A400852() {
    super(new A396684(), n -> Z.valueOf(ReducedTotientRange.squareCountPreimages(n, true).size()));
  }
}
