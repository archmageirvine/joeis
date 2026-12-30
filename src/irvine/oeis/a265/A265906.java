package irvine.oeis.a265;

import irvine.oeis.DifferenceSequence;

/**
 * A265906 a(n) = A153880(A265905(n)); also the first differences of A265905.
 * @author Gregory Morse
 */
public class A265906 extends DifferenceSequence {

  /** Construct the sequence. */
  public A265906() {
    super(1, new A265905());
  }
}
