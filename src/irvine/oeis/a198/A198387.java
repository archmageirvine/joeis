package irvine.oeis.a198;

import irvine.oeis.Combiner;

/**
 * A198387 Common differences in triples of squares in arithmetic progression.
 * @author Gregory Morse
 */
public class A198387 extends Combiner {

  /** Construct the sequence. */
  public A198387() {
    super(1, new A198385(), new A198384(), SUBTRACT);
  }
}
