package irvine.oeis.a330;

import irvine.oeis.PrimorialProductRank;
import irvine.oeis.a025.A025487;
import irvine.oeis.a283.A283980;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A330683 a(n) is the position of A283980(A025487(n)) in A025487.
 * @author Gregory Morse
 */
public class A330683 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A330683() {
    this(new A283980(), new PrimorialProductRank());
  }

  private A330683(final A283980 shift, final PrimorialProductRank rank) {
    super(1, new A025487(), v -> rank.rank(shift.a(v)));
  }
}
