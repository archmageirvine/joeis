package irvine.oeis.a130;

import irvine.oeis.triangle.DivisorAggregateRows;

/**
 * A130465 Triangle where the n-th row consists of the n smallest positive integers which are coprime to the number of divisors of n.
 * @author Gregory Morse
 */
public class A130465 extends DivisorAggregateRows {

  /** Construct the sequence. */
  public A130465() {
    super(1, 1, n -> coprimeToTau(n));
  }
}
