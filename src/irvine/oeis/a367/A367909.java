package irvine.oeis.a367;

import irvine.math.z.Z;
import irvine.oeis.BinarySetSystemSequence;

/**
 * A367909 Numbers n such that there is more than one way to choose a different binary index of each binary index of n.
 * @author Gregory Morse
 */
public class A367909 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A367909() {
    super(Relation.ANY, s -> s.representatives().compareTo(Z.ONE) > 0);
  }
}
