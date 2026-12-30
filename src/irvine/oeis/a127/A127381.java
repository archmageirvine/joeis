package irvine.oeis.a127;

import irvine.oeis.CatalanTreePermutation;

/**
 * A127381 Signature-permutation of Callan's 2006 bijection on Dyck Paths.
 * @author Gregory Morse
 */
public class A127381 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A127381() {
    super(s -> A127377.map(s.deepReverse(), false).deepReverse(), Traversal.LOCAL);
  }
}
