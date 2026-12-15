package irvine.oeis.a367;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A367907
 * @author Gregory Morse
 */
public class A367907 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A367907() {
    super(Relation.ANY, s -> s.representatives().isZero());
  }
}
