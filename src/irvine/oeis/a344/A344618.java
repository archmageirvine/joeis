package irvine.oeis.a344;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A344618 Reverse-alternating sums of standard compositions (A066099). Alternating sums of the compositions ranked by A228351.
 * @author Gregory Morse
 */
public class A344618 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A344618() {
    super(0, 0, parts -> Z.valueOf(CompositionParts.signedSum(parts, 5, true)));
  }
}
