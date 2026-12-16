package irvine.oeis.a327;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A327107 BII-numbers of set-systems with minimum vertex-degree &gt; 1.
 * @author Gregory Morse
 */
public class A327107 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A327107() {
    super(Relation.ANY, s -> s.minDegree() > 1);
  }
}
