package irvine.oeis.a277;

import irvine.oeis.FilterPositionSequence;

/**
 * A277817 Positions of zeros in A277815; sequence A277711 sorted into ascending order.
 * @author Gregory Morse
 */
public class A277817 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A277817() {
    super(0, 0, new A277815(), 0);
  }
}
