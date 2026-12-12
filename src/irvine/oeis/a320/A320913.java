package irvine.oeis.a320;

import irvine.oeis.IntersectionSequence;

/**
 * A320913 Numbers with an even number of prime factors (counted with multiplicity) that cannot be factored into squarefree semiprimes (A320891) but can be factored into distinct semiprimes (A320912).
 * @author Gregory Morse
 */
public class A320913 extends IntersectionSequence {

  /** Construct the sequence. */
  public A320913() {
    super(new A320891(), new A320912());
  }
}
