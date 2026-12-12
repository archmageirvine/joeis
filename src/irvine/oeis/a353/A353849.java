package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A353849
 * @author Gregory Morse
 */
public class A353849 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A353849() {
    super(0, 0, p -> Z.valueOf(CompositionParts.distinct(CompositionParts.runSums(p))));
  }
}
