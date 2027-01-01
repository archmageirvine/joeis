package irvine.oeis.a379;

import irvine.factor.factor.Jaguar;
import irvine.oeis.FilterSequence;
import irvine.oeis.a126.A126706;

/**
 * A379336 Numbers k such that there exists a divisor pair (d, d/k) such that one neither divides nor is coprime to the other.
 * @author Gregory Morse
 */
public class A379336 extends FilterSequence {

  /** Construct the sequence. */
  public A379336() {
    super(1, new A126706(), n -> Jaguar.factor(n).omega() >= 3 || Jaguar.factor(n).maxExponent() >= 3);
  }
}
