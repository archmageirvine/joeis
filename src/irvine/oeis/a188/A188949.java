package irvine.oeis.a188;

import irvine.oeis.GaussianPrimePower;
import irvine.oeis.PrependSequence;

/**
 * A188949 Values of y such that x^2 + y^2 = 13^n with x and y coprime and 0 &lt;= x &lt; y.
 * @author Gregory Morse
 */
public class A188949 extends PrependSequence {

  /** Construct the sequence. */
  public A188949() {
    super(0, new GaussianPrimePower(13, true), 1);
  }
}
