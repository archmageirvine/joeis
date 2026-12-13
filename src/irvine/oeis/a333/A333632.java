package irvine.oeis.a333;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A333632 Rotational period of the k-th composition in standard order; a(0) = 0.
 * @author Gregory Morse
 */
public class A333632 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A333632() {
    super(0, 0, p -> Z.valueOf(CompositionParts.period(p)));
  }
}
