package irvine.oeis.a329;

import irvine.oeis.PrimorialProductRank;
import irvine.oeis.a025.A025487;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A329898 a(n) is the position of 2*A025487(n) in A025487.
 * @author Gregory Morse
 */
public class A329898 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A329898() {
    this(new PrimorialProductRank());
  }

  private A329898(final PrimorialProductRank rank) {
    super(1, new A025487(), v -> rank.rank(v.multiply2()));
  }
}
