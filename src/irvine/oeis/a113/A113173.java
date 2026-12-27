package irvine.oeis.a113;

import irvine.oeis.a001.A001358;

/**
 * A113173 Ascending descending base exponent transform of semiprimes (A001358).
 * @author Gregory Morse
 */
public class A113173 extends A113122 {

  /** Construct the sequence. */
  public A113173() {
    super(new A001358().prepend(0));
  }
}
