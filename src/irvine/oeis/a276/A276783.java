package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.a275.A275901;
import irvine.oeis.a275.A275902;

/**
 * A276783 a(n) = A275901(n) + A275902(n).
 * @author Gregory Morse
 */
public class A276783 extends Combiner {

  /** Construct the sequence. */
  public A276783() {
    super(0, new A275901(), new A275902(), Z::add);
  }
}
