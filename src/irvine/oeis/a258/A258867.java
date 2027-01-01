package irvine.oeis.a258;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a185.A185653;

/**
 * A258867 Positions n where A185653(n) = 0.
 * @author Gregory Morse
 */
public class A258867 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A258867() {
    super(1, 0, new A185653(), 0);
  }
}
