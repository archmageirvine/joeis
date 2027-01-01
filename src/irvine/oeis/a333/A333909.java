package irvine.oeis.a333;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A333909 Numbers k such that phi(k) is the sum of 2 squares, where phi is the Euler totient function (A000010).
 * @author Gregory Morse
 */
public class A333909 extends FilterSequence {

  /** Construct the sequence. */
  public A333909() {
    super(1, new A000027(), n -> Predicates.SUM_OF_2_SQUARES.is(Functions.PHI.z(n)));
  }
}
