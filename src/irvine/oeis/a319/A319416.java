package irvine.oeis.a319;

import irvine.oeis.a001.A001477;
import irvine.oeis.base.BinaryWordResistance;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A319416 Cuts-resistance of n: number of applications of Lenormand's "raboter" map needed to transform the binary expansion of n to the empty string.
 * @author Gregory Morse
 */
public class A319416 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A319416() {
    super(0, new A001477(), BinaryWordResistance::cuts);
  }
}
