package irvine.oeis.a258;

import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005153;

/**
 * A258838 Practical numbers q with q-1 and q+1 twin primes: "Sandwiches of the second kind".
 * @author Gregory Morse
 */
public class A258838 extends FilterSequence {

  /** Construct the sequence. */
  public A258838() {
    super(1, new A005153(), k -> k.subtract(1).isProbablePrime()
      && k.add(1).isProbablePrime());
  }
}
