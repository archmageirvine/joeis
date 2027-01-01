package irvine.oeis.a173;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000796;

/**
 * A173999 Successive positions of odd digits in decimal expansion of Pi (position 0 means 3 before comma or decimal point).
 * @author Gregory Morse
 */
public class A173999 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A173999() {
    super(0, 0, new A000796(), Z::isOdd);
  }
}
