package irvine.oeis.a351;

import irvine.oeis.DistinctSequence;
import irvine.oeis.FilterSequence;
import irvine.oeis.a352.A352928;

/**
 * A351499 Odd m in A352928.
 * @author Gregory Morse
 */
public class A351499 extends DistinctSequence {

  /** Construct the sequence. */
  public A351499() {
    super(1, new FilterSequence(new A352928(), v -> v.isOdd()));
  }
}
