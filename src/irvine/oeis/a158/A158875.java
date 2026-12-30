package irvine.oeis.a158;

import irvine.oeis.a099.A099884;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A158875 Row sums of A099884, the XOR difference triangle of the powers of 2.
 * @author Gregory Morse
 */
public class A158875 extends RowSumSequence {

  /** Construct the sequence. */
  public A158875() {
    super(0, new A099884());
  }
}
