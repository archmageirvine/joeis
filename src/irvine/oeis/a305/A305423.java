package irvine.oeis.a305;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A305423 Permutation of natural numbers: a(n) = (A305421(n)+1)/2.
 * @author Gregory Morse
 */
public class A305423 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A305423() {
    super(1, new A305421(), k -> k.add(1).divide2());
  }
}
