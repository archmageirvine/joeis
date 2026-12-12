package irvine.oeis.a320;

import irvine.oeis.IntersectionSequence;

/**
 * A320893 Numbers with an even number of prime factors (counted with multiplicity) that can be factored into squarefree semiprimes (A320911) but cannot be factored into distinct semiprimes (A320892).
 * @author Gregory Morse
 */
public class A320893 extends IntersectionSequence {

  /** Construct the sequence. */
  public A320893() {
    super(new A320911(), new A320892());
  }
}
