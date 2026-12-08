package irvine.oeis.a119;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A119850 Positions where A119842 is greater than one.
 * @author Gregory Morse
 */
public class A119850 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A119850() {
    super(1, new A119842(), v -> v.compareTo(Z.ONE) > 0);
  }
}
