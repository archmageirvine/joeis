package irvine.oeis.a166;

import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005408;

/**
 * A166257 Odd numbers not of the form prime(k) + phi(prime(k)).
 * @author Gregory Morse
 */
public class A166257 extends FilterSequence {

  /** Construct the sequence. */
  public A166257() {
    super(1, new A005408(), n -> !n.add(1).divide2().isProbablePrime());
  }
}
