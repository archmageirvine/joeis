package irvine.oeis.a317;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a181.A181819;
import irvine.oeis.a318.A318285;

/**
 * A317791 Number of non-isomorphic multiset partitions of the multiset of prime indices of n (row n of A112798).
 * @author Gregory Morse
 */
public class A317791 extends LambdaSequence {

  /** Construct the sequence. */
  public A317791() {
    this(DirectSequence.create(new A181819()), DirectSequence.forceCreate(1, new A318285()));
  }

  private A317791(final DirectSequence a181819, final DirectSequence a318285) {
    super(1, n -> a318285.a(a181819.a(Z.valueOf(n))));
  }
}
