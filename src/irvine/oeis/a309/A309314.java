package irvine.oeis.a309;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A309314 BII-numbers of hyperforests.
 * @author Gregory Morse
 */
public class A309314 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A309314() {
    super(Relation.ANTICHAIN, s -> s.forest());
  }
}
