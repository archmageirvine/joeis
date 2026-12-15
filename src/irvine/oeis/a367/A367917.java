package irvine.oeis.a367;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A367917
 * @author Gregory Morse
 */
public class A367917 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A367917() {
    super(Relation.ANY, s -> s.size() == s.vertices());
  }
}
