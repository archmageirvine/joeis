package irvine.oeis.a333;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A333632
 * @author Gregory Morse
 */
public class A333632 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A333632() {
    super(0, 0, p -> Z.valueOf(CompositionParts.period(p)));
  }
}
