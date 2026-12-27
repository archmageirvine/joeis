package irvine.oeis.a094;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a007.A007953;

/**
 * A094677 Sum of digits is divisible by 10.
 * @author Gregory Morse
 */
public class A094677 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A094677() {
    super(1, 1, new A007953().skip(1), s -> s.mod(10) == 0);
  }
}
