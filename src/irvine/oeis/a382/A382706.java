package irvine.oeis.a382;

import irvine.math.z.Z;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a064.A064413;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A382706 a(n) = number of indices k, 1 &lt;= k &lt;= n, such that A064413(k) &gt; k.
 * @author Gregory Morse
 */
public class A382706 extends PartialSumSequence {

  /** Construct the sequence. */
  public A382706() {
    super(1, new SimpleTransformSequence(1, new A064413(), (n, t) -> t.compareTo(Z.valueOf(n)) > 0 ? Z.ONE : Z.ZERO));
  }
}
