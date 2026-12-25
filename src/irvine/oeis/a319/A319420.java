package irvine.oeis.a319;

import irvine.oeis.a000.A000027;
import irvine.oeis.base.BinaryWordResistance;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A319420 Irregular triangle read by rows: row n lists the cuts-resistances of the 2^n binary vectors of length n.
 * @author Gregory Morse
 */
public class A319420 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A319420() {
    super(0, new A000027(), BinaryWordResistance::cutsWithoutLeadingDigit);
  }
}
