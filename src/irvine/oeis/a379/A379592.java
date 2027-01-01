package irvine.oeis.a379;

import irvine.factor.factor.Jaguar;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001694;
import irvine.oeis.transform.ComplementaryDivisorPairs;

/**
 * A379592 Number of coreful divisor pairs (d, k/d), d | k, d &lt; k/d, such that only one divisor divides the other, where k is in A320966.
 * @author Gregory Morse
 */
public class A379592 extends ComplementaryDivisorPairs {

  /** Construct the sequence. */
  public A379592() {
    super(new FilterSequence(1, new A001694(), n -> Jaguar.factor(n).maxExponent() >= 3), Kind.COREFUL);
  }
}
