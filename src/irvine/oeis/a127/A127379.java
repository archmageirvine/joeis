package irvine.oeis.a127;

import irvine.oeis.CatalanTreePermutation;

/**
 * A127379 Signature-permutation of Callan's 2006 bijection on Dyck Paths, mirrored version (A057164-conjugate).
 * @author Gregory Morse
 */
public class A127379 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A127379() {
    super(s -> A127377.map(s, false), Traversal.LOCAL);
  }
}
