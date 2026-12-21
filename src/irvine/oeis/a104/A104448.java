package irvine.oeis.a104;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A104448 Row sums of triangle A104446.
 * @author Gregory Morse
 */
public class A104448 extends RowSumSequence {

  /** Construct the sequence. */
  public A104448() {
    super(0, new A104446());
  }
}
