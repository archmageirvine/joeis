package irvine.oeis.a352;

import irvine.oeis.triangle.AlternatingRowSumSequence;

/**
 * A352365 Alternating row sums of A352363.
 * @author Gregory Morse
 */
public class A352365 extends AlternatingRowSumSequence {

  /** Construct the sequence. */
  public A352365() {
    super(0, new A352363(), n -> n + 1);
  }
}
