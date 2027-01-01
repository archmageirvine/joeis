package irvine.oeis.a147;

import irvine.math.function.Functions;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A147849 a(n) is the smallest triangular number &gt; n-th prime.
 * @author Gregory Morse
 */
public class A147849 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A147849() {
    super(1, new A000040(), p -> Functions.TRIANGULAR.z(p.multiply(8).add(1).sqrt().add(1).divide2()));
  }
}
