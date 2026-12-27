package irvine.oeis.a113;

import irvine.oeis.a005.A005408;

/**
 * A113170 Ascending descending base exponent transform of odd numbers A005408.
 * @author Gregory Morse
 */
public class A113170 extends A113122 {

  /** Construct the sequence. */
  public A113170() {
    super(new A005408().prepend(0));
  }
}
