package irvine.oeis.a138;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000045;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A138185 Smallest prime &gt;= n-th Fibonacci number.
 * @author Gregory Morse
 */
public class A138185 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A138185() {
    super(0, new A000045(), n -> n.compareTo(Z.TWO) <= 0 ? Z.TWO : Functions.NEXT_PRIME.z(n.subtract(1)));
  }
}
