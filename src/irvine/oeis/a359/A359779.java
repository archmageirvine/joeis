package irvine.oeis.a359;

import irvine.oeis.DirichletInverseSequence;

/**
 * A359779 Dirichlet inverse of A359778, where A359778 is the number of factorizations of n into factors not divisible by p^p for any prime p (terms of A048103).
 * divisible by p^p for any prime p (terms of A048103).
 * @author Gregory Morse
 */
public class A359779 extends DirichletInverseSequence {

  /** Construct the sequence. */
  public A359779() {
    super(new A359778());
  }
}
