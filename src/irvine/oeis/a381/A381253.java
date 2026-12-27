package irvine.oeis.a381;

import irvine.oeis.PrependSequence;
import irvine.oeis.a172.A172469;

/**
 * A381253 Prime numbers whose constant congruence speed of tetration is greater than 1.
 * @author Gregory Morse
 */
public class A381253 extends PrependSequence {

  /** Construct the sequence. */
  public A381253() {
    super(1, new A172469(), 5L);
  }
}
