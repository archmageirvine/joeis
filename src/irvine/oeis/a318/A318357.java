package irvine.oeis.a318;

import irvine.oeis.DirectSequence;
import irvine.oeis.a181.A181819;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A318357 Number of non-isomorphic strict multiset partitions of the multiset of prime indices of n.
 * @author Gregory Morse
 */
public class A318357 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A318357() {
    super(1, DirectSequence.create(1, new A318287()), new A181819());
  }
}
