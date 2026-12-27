package irvine.oeis.a107;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.a096.A096234;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A107741 Smallest number m such that prime(n) = m + (digit sum of m), a(n)=0 if no such m exists.
 * @author Gregory Morse
 */
public class A107741 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A107741() {
    super(1, new A000040(), p -> Z.valueOf(Math.max(0, A096234.generator(p.longValueExact()))));
  }
}
