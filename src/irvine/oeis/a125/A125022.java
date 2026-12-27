package irvine.oeis.a125;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000161;

/**
 * A125022 Numbers with a unique partition as the sum of 2 squares x^2 + y^2.
 * @author Gregory Morse
 */
public class A125022 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A125022() {
    super(1, 0, new A000161(), Z.ONE);
  }
}
