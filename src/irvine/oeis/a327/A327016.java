package irvine.oeis.a327;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A327016 BII-numbers of finite T_0 topologies without their empty set.
 * @author Gregory Morse
 */
public class A327016 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A327016() {
    super(Relation.ANY, s -> s.topology() && s.separating());
  }
}
