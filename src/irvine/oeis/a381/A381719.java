package irvine.oeis.a381;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a382.A382080;

/**
 * A381719 Numbers whose prime indices cannot be partitioned into sets with a common sum.
 * @author Gregory Morse
 */
public class A381719 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A381719() {
    super(1, 1, new A382080(), k -> k.isZero());
  }
}
