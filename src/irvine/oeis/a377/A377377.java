package irvine.oeis.a377;

import irvine.oeis.a005.A005153;
import irvine.oeis.a378.A378202;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A377377 a(n) is the quotient of the practical number A005153(n) divided by its largest divisor that is primitive practical.
 * @author Gregory Morse
 */
public class A377377 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A377377() {
    super(1, new A005153(), k -> k.divide(A378202.largestPrimitiveDivisor(k, false)));
  }
}
