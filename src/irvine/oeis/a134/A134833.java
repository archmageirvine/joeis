package irvine.oeis.a134;

import irvine.oeis.triangle.AlternatingRowSumSequence;

/**
 * A134833 Alternating row sums of triangle A134832.
 * @author Gregory Morse
 */
public class A134833 extends AlternatingRowSumSequence {

  /** Construct the sequence. */
  public A134833() {
    super(0, new A134832(), n -> n + 1);
  }
}
