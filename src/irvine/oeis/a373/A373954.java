package irvine.oeis.a373;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A373954
 * @author Gregory Morse
 */
public class A373954 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A373954() {
    super(0, 0, p -> Z.valueOf(CompositionParts.excessCompression(p)));
  }
}
