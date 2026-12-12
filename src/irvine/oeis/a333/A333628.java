package irvine.oeis.a333;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A333628
 * @author Gregory Morse
 */
public class A333628 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A333628() {
    super(1, 1, p -> Z.valueOf(CompositionParts.resistance(p)));
  }
}
