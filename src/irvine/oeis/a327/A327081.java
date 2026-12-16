package irvine.oeis.a327;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A327081 BII-numbers of maximal uniform set-systems covering an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A327081 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A327081() {
    super(Relation.ANY, s -> s.complete() && s.initial() && s.size() != 0);
  }
}
