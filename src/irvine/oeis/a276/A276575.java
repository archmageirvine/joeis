package irvine.oeis.a276;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A276575 After a(0)=0, the first differences of A276573.
 * @author Gregory Morse
 */
public class A276575 extends PrependSequence {

  /** Construct the sequence. */
  public A276575() {
    super(0, new DifferenceSequence(1, new A276573()), 0);
  }
}
