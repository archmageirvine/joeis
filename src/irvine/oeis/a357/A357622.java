package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A357622
 * @author Gregory Morse
 */
public class A357622 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A357622() {
    super(0, 0, p -> Z.valueOf(CompositionParts.signedSum(p, 3, true)));
  }
}
