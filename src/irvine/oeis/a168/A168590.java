package irvine.oeis.a168;

import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A168590 G.f.: exp( Sum_{n&gt;=1} A168591(n)*x^n/n ), where A168591(n) = sum of the n-th power of the trinomial coefficients in row n of triangle A027907.
 * coefficients in row n of triangle A027907.
 * @author Gregory Morse
 */
public class A168590 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A168590() {
    super(new A168591().skip(1));
  }
}
