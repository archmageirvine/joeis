package irvine.oeis.a329;

import irvine.oeis.base.BinaryWordResistance;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A329860 Triangle read by rows where T(n,k) is the number of binary words of length n with cuts-resistance k.
 * @author Gregory Morse
 */
public class A329860 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A329860() {
    super(0, 0, 0, (n, k) -> BinaryWordResistance.cutsCount(n, k, false));
  }
}
