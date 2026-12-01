package irvine.oeis.a087;

import irvine.oeis.FilterSequence;
import irvine.oeis.a016.A016064;

/**
 * A087601 Primes occurring as lesser side of Heronian triangle (sides are consecutive integers, area and inradius are integers).
 * @author Sean A. Irvine
 */
public class A087601 extends FilterSequence {

  /** Construct the sequence. */
  public A087601() {
    super(1, new A016064(), PRIME);
  }
}
