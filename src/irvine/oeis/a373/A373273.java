package irvine.oeis.a373;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A373273 a(n) = sum of all distinct multiplicities in every integer partition of n.
 * @author Gregory Morse
 */
public class A373273 extends RowSumSequence {

  /** Construct the sequence. */
  public A373273() {
    super(1, new A373272());
  }
}
