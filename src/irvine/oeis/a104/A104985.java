package irvine.oeis.a104;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A104985 Row sums of triangle A104984.
 * @author Gregory Morse
 */
public class A104985 extends RowSumSequence {

  /** Construct the sequence. */
  public A104985() {
    super(0, new A104984());
  }
}
