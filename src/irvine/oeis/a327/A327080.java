package irvine.oeis.a327;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A327080 BII-numbers of maximal uniform set-systems (or complete hypergraphs).
 * @author Gregory Morse
 */
public class A327080 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A327080() {
    super(Relation.ANY, s -> s.complete());
  }
}
