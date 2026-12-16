package irvine.oeis.a309;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A309326 BII-numbers of minimal covers.
 * @author Gregory Morse
 */
public class A309326 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A309326() {
    super(Relation.ANY, s -> s.minimalCover());
  }
}
