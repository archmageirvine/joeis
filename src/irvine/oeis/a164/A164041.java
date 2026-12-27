package irvine.oeis.a164;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A164041 Primes of the form 2*p^2 + 4*p + 1, where p is also prime.
 * @author Gregory Morse
 */
public class A164041 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A164041() {
    super(1, new A164042(), v -> v.square().multiply(2).add(v.multiply(4)).add(1));
  }
}
