package irvine.oeis.a344;

import irvine.oeis.FilterSequence;
import irvine.oeis.a025.A025487;

/**
 * A344385 Numbers k of least prime signature (A025487) such that k-1 or k+1 is prime.
 * @author Gregory Morse
 */
public class A344385 extends FilterSequence {

  /** Construct the sequence. */
  public A344385() {
    super(1, new A025487(), k -> k.subtract(1).isProbablePrime() || k.add(1).isProbablePrime());
  }
}
