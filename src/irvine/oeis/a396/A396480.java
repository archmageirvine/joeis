package irvine.oeis.a396;

import irvine.math.group.TotientPreimages;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A396480 Primes p such that p-1 has primitive roots (i.e., is in A033948).
 * @author Gregory Morse
 */
public class A396480 extends FilterSequence {

  /** Construct the sequence. */
  public A396480() {
    super(1, new A000040(), n -> TotientPreimages.hasGenerator(n.subtract(1)));
  }
}
