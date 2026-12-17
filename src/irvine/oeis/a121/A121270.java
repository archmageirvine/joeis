package irvine.oeis.a121;

import irvine.oeis.a000.A000312;
import irvine.oeis.prime.PrimeSubsequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A121270 Prime Sierpinski numbers of the first kind: primes of the form k^k+1.
 * @author Georg Fischer
 */
public class A121270 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A121270() {
    super(new SimpleTransformSequence(new A000312().skip(1), k -> k.add(1)));
  }
}
