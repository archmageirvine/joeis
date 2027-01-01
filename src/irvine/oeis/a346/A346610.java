package irvine.oeis.a346;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a203.A203069;

/**
 * A346610
 * @author Gregory Morse
 */
public class A346610 extends DifferenceSequence {

  /** Construct the sequence. */
  public A346610() {
    super(1, new A203069());
  }
}
