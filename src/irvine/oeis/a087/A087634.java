package irvine.oeis.a087;

import irvine.math.z.InverseEuler;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A087634 Primes p such that the equation phi(x) = 4p has a solution, where phi is the totient function.
 * @author Sean A. Irvine
 */
public class A087634 extends FilterSequence {

  /** Construct the sequence. */
  public A087634() {
    super(1, new A000040(), p -> !InverseEuler.inversePhi(p.multiply(4)).isEmpty());
  }
}

