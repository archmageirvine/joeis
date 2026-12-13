package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.CompositionLyndonCounts;
import irvine.oeis.CompositionPartSequence;

/**
 * A334029
 * @author Gregory Morse
 */
public class A334029 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A334029() {
    super(0, 0, p -> Z.valueOf(CompositionLyndonCounts.length(p, true)));
  }
}
