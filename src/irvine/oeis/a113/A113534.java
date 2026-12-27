package irvine.oeis.a113;

import irvine.oeis.a092.A092782;

/**
 * A113534 Ascending descending base exponent transform of the flipped tribonacci substitution (A092782).
 * @author Gregory Morse
 */
public class A113534 extends A113122 {

  /** Construct the sequence. */
  public A113534() {
    super(new A092782().prepend(0));
  }
}
