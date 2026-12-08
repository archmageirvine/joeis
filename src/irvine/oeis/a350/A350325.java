package irvine.oeis.a350;

import irvine.oeis.a339.A339399;
import irvine.oeis.transform.BinomialTransform;

/**
 * A350325 Binomial transform of A339399(n).
 * @author Gregory Morse
 */
public class A350325 extends BinomialTransform {

  /** Construct the sequence. */
  public A350325() {
    super(0, new A339399());
  }
}
