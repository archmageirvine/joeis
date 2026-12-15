package irvine.oeis.a367;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A367906
 * @author Gregory Morse
 */
public class A367906 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A367906() {
    super(Relation.ANY, s -> s.representatives().signum() != 0 && s.size() != 0);
  }
}
