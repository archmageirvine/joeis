package irvine.oeis.a366;

import irvine.oeis.FilterSequence;
import irvine.oeis.a007.A007504;

/**
 * A366205 Average of a twin prime pair which is the sum of the first k primes, for some k.
 * @author Gregory Morse
 */
public class A366205 extends FilterSequence {

  /** Construct the sequence. */
  public A366205() {
    super(1, new A007504().skip(1), t -> t.subtract(1).isProbablePrime() && t.add(1).isProbablePrime());
  }
}
