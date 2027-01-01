package irvine.oeis.a218;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000032;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A218557 Smallest prime &gt;= n-th Lucas number.
 * @author Gregory Morse
 */
public class A218557 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A218557() {
    super(0, new A000032(), n -> n.compareTo(Z.TWO) <= 0 ? Z.TWO : Functions.NEXT_PRIME.z(n.subtract(1)));
  }
}
