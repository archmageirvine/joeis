package irvine.oeis.a262;

import irvine.oeis.FilterPositionSequence;

/**
 * A262393 Positions of numbers starting with 1 in A262356.
 * @author Gregory Morse
 */
public class A262393 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A262393() {
    super(1, 1, new A262356(), t -> t.toString().startsWith("1"));
  }
}
