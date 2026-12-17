package irvine.oeis.a258;

import irvine.oeis.a006.A006370;

/**
 * A258822 Number of times that k iterations of n under the '3x+1' map yield k for some k.
 * @author Gregory Morse
 */
public class A258822 extends A258772 {

  /** Construct the sequence. */
  public A258822() {
    super(new A006370(), 0);
  }
}
