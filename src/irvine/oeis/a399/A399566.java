package irvine.oeis.a399;

import irvine.math.group.ReducedTotientRange;
import irvine.math.z.Z;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A399566 Number of k such that A046073(k) = n.
 * @author Gregory Morse
 */
public class A399566 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A399566() {
    super(new A000027(), n -> Z.valueOf(ReducedTotientRange.squareCountPreimages(n, false).size()));
  }
}
