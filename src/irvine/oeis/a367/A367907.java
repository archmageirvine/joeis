package irvine.oeis.a367;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A367907 Numbers n such that it is not possible to choose a different binary index of each binary index of n.
 * @author Gregory Morse
 */
public class A367907 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A367907() {
    super(Relation.ANY, s -> s.representatives().isZero());
  }
}
