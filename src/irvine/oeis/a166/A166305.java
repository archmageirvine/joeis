package irvine.oeis.a166;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A166305 Even semiprimes k such that the largest prime factor + 8 is a prime. Also semiprimes k such that k+16 is semiprime.
 * @author Gregory Morse
 */
public class A166305 extends FilterSequence {

  /** Construct the sequence. */
  public A166305() {
    super(1, new A001358(), k -> k.isEven() && k.divide2().add(8).isProbablePrime());
  }
}
