package irvine.oeis.a326;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A326876 BII-numbers of finite topologies without their empty set.
 * @author Gregory Morse
 */
public class A326876 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A326876() {
    super(Relation.ANY, s -> s.topology());
  }
}
