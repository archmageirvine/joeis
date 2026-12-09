package irvine.oeis.a356;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A356308 a(n) = gcd(n, A356301(n)), where A356301(n) is the nearest common ancestor of A000265(sigma(n)) and A000265(n) in the A253563-tree.
 * A000265(n) in the A253563-tree.
 * @author Gregory Morse
 */
public class A356308 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A356308() {
    super(new A356301(), (n, v) -> v.gcd(n));
  }
}
