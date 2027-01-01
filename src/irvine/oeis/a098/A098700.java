package irvine.oeis.a098;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a099.A099302;

/**
 * A098700 Numbers k such that x' = k has no integer solution, where x' is the arithmetic derivative of x.
 * @author Gregory Morse
 */
public class A098700 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A098700() {
    super(1, 2, new A099302(), Z::isZero);
  }
}
