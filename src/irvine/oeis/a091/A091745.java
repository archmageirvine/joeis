package irvine.oeis.a091;

import irvine.oeis.a060.A060063;
import irvine.oeis.triangle.AlternatingRowSumSequence;

/**
 * A091745 Alternating row sums of triangle A060063.
 * @author Gregory Morse
 */
public class A091745 extends AlternatingRowSumSequence {

  /** Construct the sequence. */
  public A091745() {
    super(0, new A060063(), n -> n + 1);
  }
}
