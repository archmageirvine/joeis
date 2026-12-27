package irvine.oeis.a113;

import irvine.oeis.a003.A003842;

/**
 * A113533 Ascending descending base exponent transform of the infinite Fibonacci word (A003842).
 * @author Gregory Morse
 */
public class A113533 extends A113122 {

  /** Construct the sequence. */
  public A113533() {
    super(new A003842().prepend(0));
  }
}
