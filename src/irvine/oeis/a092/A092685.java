package irvine.oeis.a092;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A092685 Row sums of triangle A092683, in which the convolution of each row with {1,1} produces a triangle that, when flattened, equals the flattened form of A092683.
 * @author Gregory Morse
 */
public class A092685 extends RowSumSequence {
  /** Construct the sequence. */
  public A092685() {
    super(0, new A092683());
  }
}
