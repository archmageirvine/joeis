package irvine.oeis.a392;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A392369
 * @author Gregory Morse
 */
public class A392369 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A392369() {
    super(0, 0, p -> Z.valueOf(CompositionParts.reverseParitySum(p, 0)));
  }
}
