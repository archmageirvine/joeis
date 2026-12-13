package irvine.oeis.a392;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A392370 Sum of even-indexed parts of the reversed n-th composition in standard order.
 * @author Gregory Morse
 */
public class A392370 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A392370() {
    super(0, 0, p -> Z.valueOf(CompositionParts.reverseParitySum(p, 1)));
  }
}
