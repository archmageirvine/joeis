package irvine.oeis.a123;

import irvine.oeis.CatalanTreePermutation;

/**
 * A123714 Signature permutation of a nonrecursive Catalan automorphism: row 1786785 of table A089840.
 * @author Gregory Morse
 */
public class A123714 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A123714() {
    super(s -> A123713.rotate(s, true), Traversal.LOCAL);
  }
}
