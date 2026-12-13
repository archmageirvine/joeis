package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.CompositionLyndonCounts;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A334297 Length of the Lyndon factorization of the reversed n-th composition in standard order.
 * @author Gregory Morse
 */
public class A334297 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A334297() {
    super(0, 0, p -> Z.valueOf(CompositionLyndonCounts.length(CompositionParts.reverse(p), false)));
  }
}
