package irvine.oeis.a119;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A119847 Positions where A119842 is zero.
 * @author Gregory Morse
 */
public class A119847 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A119847() {
    super(1, new A119842(), Z::isZero);
  }
}
