package irvine.oeis.a374;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a005.A005836;
import irvine.oeis.a289.A289831;

/**
 * A374363 a(n) is the greatest term t &lt;= n of A005836 such that n - t also belongs to A005836.
 * @author Gregory Morse
 */
public class A374363 extends LambdaSequence {

  /** Construct the sequence. */
  public A374363() {
    this(DirectSequence.forceCreate(1, new A005836()), DirectSequence.forceCreate(0, new A289831()));
  }

  private A374363(final DirectSequence a005836, final DirectSequence a289831) {
    super(0, n -> a005836.a(a289831.a(Z.valueOf(n)).add(1)));
  }
}
