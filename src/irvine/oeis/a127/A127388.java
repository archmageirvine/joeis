package irvine.oeis.a127;

import irvine.oeis.CatalanTreePermutation;

/**
 * A127388 Signature-permutation of a Catalan automorphism, a self-inverse variant of A127379.
 * @author Gregory Morse
 */
public class A127388 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A127388() {
    super(s -> A127377.map(s, true), Traversal.LOCAL);
  }
}
