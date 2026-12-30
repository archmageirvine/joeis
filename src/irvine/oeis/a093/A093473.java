package irvine.oeis.a093;

import irvine.oeis.a001.A001622;
import irvine.oeis.a090.A090897;

/**
 * A093473 a(n) = the next n digits of phi, the golden ratio.
 * @author Gregory Morse
 */
public class A093473 extends A090897 {

  /** Construct the sequence. */
  public A093473() {
    super(new A001622());
  }
}
