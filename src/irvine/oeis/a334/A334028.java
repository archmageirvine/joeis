package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A334028
 * @author Gregory Morse
 */
public class A334028 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A334028() {
    super(0, 0, p -> Z.valueOf(CompositionParts.distinct(p)));
  }
}
