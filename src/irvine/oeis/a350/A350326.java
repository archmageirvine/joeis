package irvine.oeis.a350;

import irvine.oeis.a339.A339443;
import irvine.oeis.transform.BinomialTransform;

/**
 * A350326 Binomial transform of A339443(n).
 * @author Gregory Morse
 */
public class A350326 extends BinomialTransform {

  /** Construct the sequence. */
  public A350326() {
    super(0, new A339443());
  }
}
