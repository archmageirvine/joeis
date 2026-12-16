package irvine.oeis.a393;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a392.A392177;

/**
 * A393452 First differences of A392177.
 * @author Gregory Morse
 */
public class A393452 extends DifferenceSequence {

  /** Construct the sequence. */
  public A393452() {
    super(0, new A392177());
  }
}
