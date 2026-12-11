package irvine.oeis.a327;

import irvine.math.partition.EqualPrimeIndexWeight;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A327908 Nonprime squarefree numbers whose prime indices all have the same Omega (A001222) and the same sum of prime indices (A056239).
 * @author Gregory Morse
 */
public class A327908 extends FilterSequence {

  /** Construct the sequence. */
  public A327908() {
    super(1, new A000027(), n -> EqualPrimeIndexWeight.nested(n, true));
  }
}
