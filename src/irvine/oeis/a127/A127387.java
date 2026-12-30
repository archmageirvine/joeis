package irvine.oeis.a127;

import irvine.oeis.CatalanTreePermutation;

/**
 * A127387 Signature-permutation of a Catalan automorphism, a self-inverse variant of A127377.
 * @author Gregory Morse
 */
public class A127387 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A127387() {
    super(s -> A127377.transform(s, true), Traversal.LOCAL);
  }
}
