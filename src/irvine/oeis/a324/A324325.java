package irvine.oeis.a324;

import irvine.oeis.Combiner;
import irvine.oeis.a318.A318284;

/**
 * A324325 Number of non-crossing multiset partitions of a multiset whose multiplicities are the prime indices of n.
 * @author Gregory Morse
 */
public class A324325 extends Combiner {

  /** Construct the sequence. */
  public A324325() {
    super(new A318284(), new A324326(), SUBTRACT);
  }
}
