package irvine.oeis.a352;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A352517
 * @author Gregory Morse
 */
public class A352517 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A352517() {
    super(0, 0, p -> Z.valueOf(CompositionParts.indexComparisons(p, c -> c >= 0)));
  }
}
