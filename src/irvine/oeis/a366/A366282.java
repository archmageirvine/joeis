package irvine.oeis.a366;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A366282 a(n) = A366275(n) - n, where A366275 is the Cat's tongue permutation.
 * @author Gregory Morse
 */
public class A366282 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A366282() {
    super(0, new A366275(), (n, v) -> v.subtract(n));
  }
}
