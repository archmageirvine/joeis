package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A376588 Inflection and undulation points in the sequence of non-perfect-powers (A007916).
 * @author Gregory Morse
 */
public class A376588 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A376588() {
    super(1, 1, new A376562(), Z::isZero);
  }
}
