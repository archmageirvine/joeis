package irvine.oeis.a135;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A135067 Palindromic cubes p^3, where p is a prime.
 * @author Gregory Morse
 */
public class A135067 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A135067() {
    super(1, new A135066(), t -> t.pow(3));
  }
}
