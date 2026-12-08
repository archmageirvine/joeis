package irvine.oeis.a233;

import irvine.oeis.LambdaSequence;

/**
 * A233531 G.f. A(x) such that triangle A233530, which transforms diagonals in the table of successive iterations of A(x), consists of all zeros after row 1.
 * A(x), consists of all zeros after row 1.
 * @author Gregory Morse
 */
public class A233531 extends LambdaSequence {

  /** Construct the sequence. */
  public A233531() {
    super(1, new A233530()::rootCoefficient);
  }
}
