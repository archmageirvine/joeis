package irvine.oeis.a084;

import irvine.oeis.PartialProductSequence;
import irvine.oeis.a083.A083566;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A084723 Primes arising in A083566. a(n) = n-th partial product of A083566 + 2.
 * @author Gregory Morse
 */
public class A084723 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A084723() {
    super(1, new PartialProductSequence(1, new A083566()), k -> k.add(2));
  }
}
