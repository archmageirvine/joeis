package irvine.oeis.a338;

import irvine.oeis.a000.A000926;

/**
 * A338088 Smallest prime numbers which can be represented as x^2 + h*y^2 with x &gt; 0 for every h in the first n idoneal numbers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A338088 extends A338087 {

  /** Construct the sequence. */
  public A338088() {
    super(new A000926());
  }
}
