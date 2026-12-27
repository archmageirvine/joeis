package irvine.oeis.a099;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A099928 Row sums of Pellonomial triangle A099927.
 * @author Gregory Morse
 */
public class A099928 extends RowSumSequence {

  /** Construct the sequence. */
  public A099928() {
    super(0, new A099927());
  }
}
