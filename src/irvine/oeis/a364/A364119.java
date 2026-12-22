package irvine.oeis.a364;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;

/**
 * A364119 a(n) = 7*A364115(n) - 17*A364115(n-1).
 * @author Gregory Morse
 */
public class A364119 extends LambdaSequence {

  /** Construct the sequence. */
  public A364119() {
    this(DirectSequence.forceCreate(0, new A364115()));
  }

  private A364119(final DirectSequence a364115) {
    super(1, n ->
      a364115.a(Z.valueOf(n)).multiply(7).subtract(a364115.a(Z.valueOf(n).subtract(1)).multiply(17)));
  }
}
