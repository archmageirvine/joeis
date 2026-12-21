package irvine.oeis.a374;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a005.A005836;
import irvine.oeis.a289.A289814;

/**
 * A374362 a(n) is the least term t of A005836 such that n - t also belongs to A005836.
 * @author Gregory Morse
 */
public class A374362 extends LambdaSequence {

  /** Construct the sequence. */
  public A374362() {
    this(DirectSequence.forceCreate(1, new A005836()), DirectSequence.create(new A289814()));
  }

  private A374362(final DirectSequence a005836, final DirectSequence a289814) {
    super(0, n -> a005836.a(a289814.a(Z.valueOf(n)).add(1)));
  }
}
