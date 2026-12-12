package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A357181
 * @author Gregory Morse
 */
public class A357181 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A357181() {
    super(0, 0, p -> Z.valueOf(CompositionParts.last(CompositionParts.runLengths(p))));
  }
}
