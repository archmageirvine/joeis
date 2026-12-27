package irvine.oeis.a206;

import irvine.math.function.Functions;
import irvine.oeis.triangle.DivisorAggregateRows;

/**
 * A206778 Irregular triangle in which n-th row lists squarefree divisors (A005117) of n.
 * @author Gregory Morse
 */
public class A206778 extends DivisorAggregateRows {

  /** Construct the sequence. */
  public A206778() {
    super(1, 1, n -> filter(divisors(n), d -> Functions.RAD.z(d).equals(d)));
  }
}
