package irvine.oeis.a141;

import irvine.math.z.Z;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A141739 Cumulative sums of the rows of triangle A141727.
 * @author Gregory Morse
 */
public class A141739 extends PartialSumSequence {

  /** Construct the sequence. */
  public A141739() {
    super(0, new SimpleTransformSequence(1, new A141733(), v -> Z.valueOf(v.bitCount())));
  }
}
