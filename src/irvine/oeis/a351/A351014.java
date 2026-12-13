package irvine.oeis.a351;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A351014
 * @author Gregory Morse
 */
public class A351014 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A351014() {
    super(0, 0, p -> Z.valueOf(CompositionParts.distinctRuns(p)));
  }
}
