package irvine.oeis.a396;

import irvine.math.group.ReducedTotientRange;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A396684 Numbers k such that 2*k is the range of A002322, the reduced totient function.
 * @author Gregory Morse
 */
public class A396684 extends FilterSequence {

  /** Construct the sequence. */
  public A396684() {
    super(new A000027(), n -> ReducedTotientRange.contains(n.multiply2()));
  }
}
