package irvine.oeis.a179;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a000.A000217;
import irvine.oeis.a169.A169911;

/**
 * A179653 Triangular numbers (A000217) which are also primes in carryless digital root arithmetic in base 10 (A169911).
 * @author Gregory Morse
 */
public class A179653 extends IntersectionSequence {

  /** Construct the sequence. */
  public A179653() {
    super(new A000217(), new A169911());
  }
}
