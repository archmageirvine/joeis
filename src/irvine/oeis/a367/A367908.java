package irvine.oeis.a367;

import irvine.math.z.Z;
import irvine.oeis.BinarySetSystemSequence;

/**
 * A367908 Numbers n such that there is only one way to choose a different binary index of each binary index of n.
 * @author Gregory Morse
 */
public class A367908 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A367908() {
    super(Relation.ANY, s -> s.representatives().equals(Z.ONE) && s.size() != 0);
  }
}
