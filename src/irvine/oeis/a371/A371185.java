package irvine.oeis.a371;

import irvine.factor.factor.Jaguar;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a001.A001694;

/**
 * A371185 Indices of the cubefull numbers in the sequence of powerful numbers.
 * @author Gregory Morse
 */
public class A371185 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A371185() {
    super(1, 1, new A001694(), n -> n.isOne() || Jaguar.factor(n).minExponent() >= 3);
  }
}
