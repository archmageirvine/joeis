package irvine.oeis.a130;

import irvine.oeis.CatalanTreePermutation;
import irvine.oeis.a074.A074684;

/**
 * A130921 Signature permutation of a Catalan automorphism: composition of automorphisms *A074684 and *A057164.
 * @author Gregory Morse
 */
public class A130921 extends CatalanTreePermutation {

  /** Construct the sequence. */
  public A130921() {
    super(s -> A074684.s074684(s.deepReverse()), Traversal.LOCAL);
  }
}
