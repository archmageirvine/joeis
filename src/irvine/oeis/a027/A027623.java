package irvine.oeis.a027;

import irvine.oeis.PrependSequence;
import irvine.oeis.a037.A037234;

/**
 * A027623 a(0) = 1; for n &gt; 0, a(n) = number of rings with n elements.
 * @author Gregory Morse
 */
public class A027623 extends PrependSequence {

  /** Construct the sequence. */
  public A027623() {
    super(0, new A037234().skip(), 1);
  }
}
