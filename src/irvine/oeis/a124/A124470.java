package irvine.oeis.a124;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A124470 Row sums of the triangle A124469, in which row n equals the inverse binomial transform of column n in the triangle A124460.
 * triangle A124460.
 * @author Gregory Morse
 */
public class A124470 extends RowSumSequence {

  /** Construct the sequence. */
  public A124470() {
    super(new A124469());
  }
}
