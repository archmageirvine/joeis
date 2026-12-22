package irvine.oeis.a208;

import irvine.oeis.LambdaSequence;
import irvine.oeis.triangle.DirectArray;

/**
 * A208533 Number of n-bead necklaces of n colors not allowing reversal, with no adjacent beads having the same color.
 * @author Gregory Morse
 */
public class A208533 extends LambdaSequence {

  private static final DirectArray NECKLACES = new A208535();

  /** Construct the sequence. */
  public A208533() {
    super(1, n -> NECKLACES.a(n, n));
  }
}
