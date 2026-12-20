package irvine.oeis.a188;

import irvine.oeis.GaussianPrimePower;
import irvine.oeis.PrependSequence;

/**
 * A188948 Values of x such that x^2 + y^2 = 13^n with x and y coprime and 0 &lt;= x &lt; y.
 * @author Gregory Morse
 */
public class A188948 extends PrependSequence {

  /** Construct the sequence. */
  public A188948() {
    super(0, new GaussianPrimePower(13, false), 0);
  }
}
