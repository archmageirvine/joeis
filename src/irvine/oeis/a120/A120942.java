package irvine.oeis.a120;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a003.A003586;

/**
 * A120942 3-smooth numbers 2^i*3^j where i and j are regular 3-smooth numbers.
 * @author Gregory Morse
 */
public class A120942 extends FilterSequence {

  /** Construct the sequence. */
  public A120942() {
    super(1, new A003586(), n -> n.mod(6) == 0
      && Predicates.SMOOTH.is(3, n.getLowestSetBit()) && Predicates.SMOOTH.is(3, Functions.VALUATION.l(n, 3)));
  }
}
