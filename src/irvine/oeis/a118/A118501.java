package irvine.oeis.a118;

import irvine.oeis.FilterIndexSequence;
import irvine.oeis.a099.A099204;
import irvine.oeis.a109.A109611;

/**
 * A118501 A variation on Flavius's sieves (A099204, A099243): Start with the Chen numbers; at the k-th sieving step, remove every p-th term of the sequence remaining after the (k-1)-st sieving step, where p is the k-th prime; iterate.
 * @author Gregory Morse
 */
public class A118501 extends FilterIndexSequence {

  /** Construct the sequence. */
  public A118501() {
    super(1, new A109611(), new A099204());
  }
}
