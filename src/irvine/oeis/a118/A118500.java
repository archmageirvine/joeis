package irvine.oeis.a118;

import irvine.oeis.FilterIndexSequence;
import irvine.oeis.a000.A000960;
import irvine.oeis.a109.A109611;

/**
 * A118500 A variation on Flavius's sieves (A000960, A099207): Start with the Chen primes; at the k-th sieving step, remove every (k+1)-st term of the sequence remaining after the (k-1)-st sieving step; iterate.
 * @author Gregory Morse
 */
public class A118500 extends FilterIndexSequence {

  /** Construct the sequence. */
  public A118500() {
    super(0, new A109611(), new A000960());
  }
}
