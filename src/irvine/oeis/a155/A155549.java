package irvine.oeis.a155;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a064.A064413;

/**
 * A155549 EKG exceptional numbers: A064413(n) =/= p and A064413(n) &lt;= n - 1.
 * @author Gregory Morse
 */
public class A155549 extends FilterSequence {

  /** Construct the sequence. */
  public A155549() {
    super(1, new A064413(), 1, (n, t) -> t.compareTo(Z.valueOf(n)) < 0 && !t.isProbablePrime());
  }
}
