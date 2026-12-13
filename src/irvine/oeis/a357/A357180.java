package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A357180 First run-length of the n-th composition in standard order.
 * @author Gregory Morse
 */
public class A357180 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A357180() {
    super(0, 0, p -> Z.valueOf(p.length == 0 ? 0 : CompositionParts.runLengths(p)[0]));
  }
}
