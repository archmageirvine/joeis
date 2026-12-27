package irvine.oeis.a379;

import irvine.oeis.a000.A000002;

/**
 * A379047 Rectangular array read by descending antidiagonals: the Type 2 runlength index array of A000002 (the Kolakoski sequence); see Comments.
 * @author Gregory Morse
 */
public class A379047 extends A379046 {

  /** Construct the sequence. */
  public A379047() {
    super(new A000002(), true);
  }
}
