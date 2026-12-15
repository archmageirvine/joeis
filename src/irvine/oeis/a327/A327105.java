package irvine.oeis.a327;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A327105
 * @author Gregory Morse
 */
public class A327105 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A327105() {
    super(Relation.ANY, s -> s.minDegree() == 1);
  }
}
