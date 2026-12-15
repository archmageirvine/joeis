package irvine.oeis.a330;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A330296
 * @author Gregory Morse
 */
public class A330296 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A330296() {
    super(Relation.DISJOINT, s -> s.size() >= 2);
  }
}
