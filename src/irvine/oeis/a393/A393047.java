package irvine.oeis.a393;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a003.A003415;

/**
 * A393047 Numbers such that the least prime not dividing their arithmetic derivative is 7.
 * @author Gregory Morse
 */
public class A393047 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A393047() {
    super(2, new A003415().skip(2), d -> d.mod(30) == 0 && d.mod(7) != 0);
  }
}
