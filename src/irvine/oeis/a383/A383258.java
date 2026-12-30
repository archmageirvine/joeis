package irvine.oeis.a383;

import irvine.oeis.a064.A064664;
import irvine.oeis.a265.A265576;

/**
 * A383258 LCM-transform of A064664 (the inverse of the EKG-sequence).
 * @author Gregory Morse
 */
public class A383258 extends A265576 {

  /** Construct the sequence. */
  public A383258() {
    super(new A064664());
  }
}
