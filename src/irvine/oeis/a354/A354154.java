package irvine.oeis.a354;

import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a090.A090252;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A354154 a(1) = 0; for n&gt;1, a(n) = prime(n-1) - A090252(n).
 * @author Gregory Morse
 */
public class A354154 extends PrependSequence {

  /** Construct the sequence. */
  public A354154() {
    super(1, new PairTransformSequence(2, new A000040(), new A090252().skip(), (n, p, a) -> p.subtract(a)), 0);
  }
}
