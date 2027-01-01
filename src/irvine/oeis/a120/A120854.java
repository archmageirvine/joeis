package irvine.oeis.a120;

import irvine.oeis.a117.A117270;
import irvine.oeis.a117.A117939;

/**
 * A120854 Matrix log of A117939, read by rows, consisting only of 0's, 3's and signed 2's.
 * @author Gregory Morse
 */
public class A120854 extends A117270 {

  /** Construct the sequence. */
  public A120854() {
    super(new A117939());
  }
}
