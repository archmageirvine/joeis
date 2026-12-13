package irvine.oeis.a163;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A163533
 * @author Gregory Morse
 */
public class A163533 extends PrependSequence {

  /** Construct the sequence. */
  public A163533() {
    super(0, new DifferenceSequence(1, new A163529()), 0);
  }
}
