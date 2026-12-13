package irvine.oeis.a373;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A373954 Excess run-compression of standard compositions. Sum of all parts minus sum of compressed parts of the n-th integer composition in standard order.
 * @author Gregory Morse
 */
public class A373954 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A373954() {
    super(0, 0, p -> Z.valueOf(CompositionParts.excessCompression(p)));
  }
}
