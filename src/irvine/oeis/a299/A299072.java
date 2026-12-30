package irvine.oeis.a299;

import irvine.oeis.FilterSequence;

/**
 * A299072 Sequence is an irregular triangle read by rows with zeros removed where T(n,k) is the number of compositions of n whose standard factorization into Lyndon words has k distinct factors.
 * @author Gregory Morse
 */
public class A299072 extends FilterSequence {

  /** Construct the sequence. */
  public A299072() {
    super(1, new A299070(), NONZERO);
  }
}
