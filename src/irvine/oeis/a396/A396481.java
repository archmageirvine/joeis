package irvine.oeis.a396;

import irvine.math.group.TotientPreimages;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A396481 Primes p such that p-1 does not have primitive roots (i.e., is in A033949).
 * @author Gregory Morse
 */
public class A396481 extends FilterSequence {

  /** Construct the sequence. */
  public A396481() {
    super(1, new A000040(), n -> !TotientPreimages.hasGenerator(n.subtract(1)));
  }
}
